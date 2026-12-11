package edu.apu.cevms;

import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.PBEKeySpec;
import java.io.IOException;
import java.nio.file.Path;
import java.security.SecureRandom;
import java.time.LocalDateTime;
import java.util.*;

/** Business rules shared by all five dashboards. Every successful change saves to .txt. */
public class EventService {
    private final TextStore store;
    private Account current;
    public EventService(Path dataFile) throws IOException { store=new TextStore(dataFile); seed(); }
    public Account current() { return current; }
    public boolean needsFirstManager() { return store.all("user").isEmpty(); }
    public List<Record> all(String type) { return store.all(type); }
    public Record get(String type,String id) { return store.find(type,id); }
    public void logout() { current=null; }
    private void seed() throws IOException {
        if(store.all("policy").isEmpty()) store.add(new Record("policy").set("name","Standard").set("capacity",500).set("refundHours",48));
        if(store.all("category").isEmpty()) for(String name:new String[]{"Academic","Sports","Culture","Technology","Community"}) store.add(new Record("category").set("name",name).set("active",true));
        store.save();
    }
    private static String required(String value,String label) { if(value==null||value.isBlank()) throw new IllegalArgumentException(label+" is required"); return value.trim(); }
    private static int positive(String value,String label) { try { int n=Integer.parseInt(value); if(n<=0) throw new NumberFormatException(); return n; } catch(NumberFormatException e) { throw new IllegalArgumentException(label+" must be a positive whole number"); } }
    private static int nonnegative(String value,String label) { try { int n=Integer.parseInt(value); if(n<0) throw new NumberFormatException(); return n; } catch(NumberFormatException e) { throw new IllegalArgumentException(label+" must be zero or more"); } }
    private static double money(String value) { try { double n=Double.parseDouble(value); if(!Double.isFinite(n)||n<0) throw new NumberFormatException(); return Math.round(n*100.0)/100.0; } catch(NumberFormatException e) { throw new IllegalArgumentException("Fee/amount must be zero or more"); } }
    private static LocalDateTime date(String value) { try { return LocalDateTime.parse(value); } catch(Exception e) { throw new IllegalArgumentException("Use date and time format YYYY-MM-DDTHH:MM (for example 2027-01-15T09:00)"); } }
    private void role(Role wanted) { if(current==null||current.role()!=wanted||!current.data().get("active").equals("true")) throw new IllegalStateException(wanted.label()+" access required"); }
    private void owner(Record event) { role(Role.EVENT_ORGANISER); if(!event.get("organiser").equals(current.id())) throw new IllegalStateException("This event belongs to another organiser"); }
    private Record event(String id) { return get("event",id); }
    private Record registration(String id) { return get("registration",id); }
    private void save() throws IOException { store.save(); }
    private static String hash(char[] password,String salt) {
        try { PBEKeySpec spec=new PBEKeySpec(password,Base64.getDecoder().decode(salt),120000,256); byte[] bytes=SecretKeyFactory.getInstance("PBKDF2WithHmacSHA256").generateSecret(spec).getEncoded(); spec.clearPassword(); return Base64.getEncoder().encodeToString(bytes); }
        catch(Exception e) { throw new IllegalStateException("Password hashing failed",e); }
    }
    public synchronized Record createUser(String name,String email,char[] password,Role role) throws IOException {
        if(!needsFirstManager()) role(Role.EVENT_MANAGER);
        else if(role!=Role.EVENT_MANAGER) throw new IllegalStateException("First account must be an Event Manager");
        return newUser(name,email,password,role);
    }
    public synchronized Record signup(String name,String email,char[] password) throws IOException { if(needsFirstManager()) throw new IllegalStateException("Create the first Event Manager first"); return newUser(name,email,password,Role.PARTICIPANT); }
    private Record newUser(String name,String email,char[] password,Role role) throws IOException {
        name=required(name,"Name"); email=required(email,"Email").toLowerCase(Locale.ROOT);
        if(password.length<8) throw new IllegalArgumentException("Password needs at least 8 characters");
        for(Record r:all("user")) if(r.get("email").equals(email)) throw new IllegalArgumentException("Email already exists");
        byte[] salt=new byte[16]; new SecureRandom().nextBytes(salt); String saltText=Base64.getEncoder().encodeToString(salt);
        Record r=new Record("user").set("name",name).set("email",email).set("phone","").set("role",role.name()).set("active",true).set("salt",saltText).set("hash",hash(password,saltText));
        store.add(r); save(); Arrays.fill(password,'\0'); return r;
    }
    public synchronized Account login(String email,char[] password) {
        for(Record r:all("user")) if(r.get("email").equalsIgnoreCase(email.trim()) && r.get("active").equals("true") && r.get("hash").equals(hash(password,r.get("salt")))) { Arrays.fill(password,'\0'); current=Account.from(r); return current; }
        Arrays.fill(password,'\0'); throw new IllegalArgumentException("Invalid email, password, or inactive account");
    }
    public synchronized void account(String id,Role role,boolean active) throws IOException { role(Role.EVENT_MANAGER); Record r=get("user",id); if(r.id().equals(current.id())&&(!active||role!=Role.EVENT_MANAGER)) throw new IllegalArgumentException("Cannot remove your own manager access"); r.set("role",role).set("active",active); save(); }
    public synchronized void profile(String name,String phone) throws IOException { if(current==null) throw new IllegalStateException("Sign in first"); current.data().set("name",required(name,"Name")).set("phone",phone.trim()); save(); }
    public synchronized void category(String name) throws IOException { role(Role.EVENT_MANAGER); name=required(name,"Category"); for(Record r:all("category")) if(r.get("name").equalsIgnoreCase(name)) throw new IllegalArgumentException("Category already exists"); store.add(new Record("category").set("name",name).set("active",true)); save(); }
    public synchronized void policy(String name,String cap,String hours) throws IOException { role(Role.EVENT_MANAGER); store.add(new Record("policy").set("name",required(name,"Policy")).set("capacity",positive(cap,"Capacity")).set("refundHours",nonnegative(hours,"Refund hours"))); save(); }
    public synchronized Record createEvent(Map<String,String> f) throws IOException {
        role(Role.EVENT_ORGANISER); String title=required(f.get("title"),"Title"); get("category",required(f.get("category"),"Category ID")); get("policy",required(f.get("policy"),"Policy ID"));
        LocalDateTime start=date(f.get("start")), end=date(f.get("end")), deadline=date(f.get("deadline"));
        if(!end.isAfter(start)||deadline.isAfter(start)||!start.isAfter(LocalDateTime.now())) throw new IllegalArgumentException("Use a future start, end after start, and registration deadline no later than start");
        int cap=positive(f.get("capacity"),"Capacity"); if(cap>get("policy",f.get("policy")).number("capacity")) throw new IllegalArgumentException("Capacity exceeds policy limit");
        Record r=new Record("event").set("organiser",current.id()).set("title",title).set("description",f.getOrDefault("description","")).set("category",f.get("category")).set("policy",f.get("policy")).set("start",start).set("end",end).set("deadline",deadline).set("capacity",cap).set("fee",money(f.get("fee"))).set("status","draft").set("remarks","").set("venue",""); store.add(r); save(); return r;
    }
    public synchronized void editEvent(String id,Map<String,String> f) throws IOException {
        Record e=event(id); owner(e); if(!List.of("draft","rejected").contains(e.get("status"))) throw new IllegalStateException("Only draft or rejected events can be edited");
        if(!f.containsKey("title")) throw new IllegalArgumentException("Missing event fields");
        get("category",required(f.get("category"),"Category ID")); get("policy",required(f.get("policy"),"Policy ID"));
        LocalDateTime start=date(f.get("start")),end=date(f.get("end")),deadline=date(f.get("deadline")); if(!end.isAfter(start)||deadline.isAfter(start)||!start.isAfter(LocalDateTime.now())) throw new IllegalArgumentException("Invalid event dates");
        int cap=positive(f.get("capacity"),"Capacity"); if(cap>get("policy",f.get("policy")).number("capacity")) throw new IllegalArgumentException("Capacity exceeds policy limit");
        e.set("title",required(f.get("title"),"Title")).set("description",f.getOrDefault("description","")).set("category",f.get("category")).set("policy",f.get("policy")).set("start",start).set("end",end).set("deadline",deadline).set("capacity",cap).set("fee",money(f.get("fee"))); save();
    }
    public synchronized void submit(String id) throws IOException { Record e=event(id); owner(e); if(!List.of("draft","rejected").contains(e.get("status"))) throw new IllegalStateException("Only draft/rejected events can be submitted"); e.set("status","submitted"); save(); }
    public synchronized void reviewEvent(String id,boolean approve,String remarks) throws IOException { role(Role.EVENT_MANAGER); Record e=event(id); if(!e.get("status").equals("submitted")) throw new IllegalStateException("Only submitted events can be reviewed"); if(!approve) { releaseVenue(e); e.set("status","rejected"); } else e.set("status","approved"); e.set("remarks",remarks); save(); }
    private void releaseVenue(Record e) { e.set("venue",""); for(Record r:all("request")) if(r.get("event").equals(e.id())&&r.get("status").equals("approved")) r.set("status","rejected").set("reason","Event rejected"); }
    public synchronized void cancelEvent(String id,String reason) throws IOException { role(Role.EVENT_MANAGER); Record e=event(id); if(List.of("cancelled","completed").contains(e.get("status"))) throw new IllegalStateException("Event already ended"); e.set("status","cancelled").set("remarks",required(reason,"Reason")); releaseVenue(e); for(Record r:all("registration")) if(r.get("event").equals(id)&&r.get("payment").equals("verified")) { store.add(new Record("refund").set("registration",r.id()).set("amount",e.get("fee")).set("status","pending").set("reason","Event cancelled")); r.set("payment","refund_pending"); } save(); }
    public synchronized void venue(String id,String name,String capacity,String location,String facilities,boolean active) throws IOException { role(Role.VENUE_OFFICER); Record v=id.isBlank()?new Record("venue"):get("venue",id); int cap=positive(capacity,"Capacity"); for(Record e:all("event")) if(e.get("venue").equals(v.id())&&List.of("submitted","approved","open","closed").contains(e.get("status"))) { if(!active) throw new IllegalStateException("Venue has an active booking"); if(cap<e.number("capacity")) throw new IllegalStateException("Venue capacity is below a booked event"); } v.set("name",required(name,"Name")).set("capacity",cap).set("location",required(location,"Location")).set("facilities",facilities).set("active",active); if(id.isBlank()) store.add(v); save(); }
    public synchronized void requestVenue(String eventId,String venueId) throws IOException { Record e=event(eventId); owner(e); Record v=get("venue",venueId); if(!v.get("active").equals("true")) throw new IllegalStateException("Venue inactive"); if(!List.of("submitted","approved").contains(e.get("status"))) throw new IllegalStateException("Submit the proposal first"); if(!e.get("venue").isBlank()) throw new IllegalStateException("Venue already confirmed"); for(Record r:all("request")) if(r.get("event").equals(eventId)&&r.get("status").equals("pending")) throw new IllegalStateException("A venue request is pending"); store.add(new Record("request").set("event",eventId).set("venue",venueId).set("organiser",current.id()).set("status","pending").set("reason","")); save(); }
    public synchronized void reviewVenue(String id,boolean approve,String reason) throws IOException {
        role(Role.VENUE_OFFICER); Record r=get("request",id); if(!r.get("status").equals("pending")) throw new IllegalStateException("Request already reviewed"); Record e=event(r.get("event")),v=get("venue",r.get("venue"));
        if(approve) { if(!v.get("active").equals("true")||v.number("capacity")<e.number("capacity")) throw new IllegalStateException("Venue unavailable or too small"); if(!List.of("submitted","approved").contains(e.get("status"))) throw new IllegalStateException("Event not submitted/approved"); if(!e.get("venue").isBlank()) throw new IllegalStateException("Event already has a venue"); for(Record other:all("event")) if(!other.id().equals(e.id())&&other.get("venue").equals(v.id())&&!List.of("rejected","cancelled").contains(other.get("status"))&&date(e.get("start")).isBefore(date(other.get("end")))&&date(other.get("start")).isBefore(date(e.get("end")))) throw new IllegalStateException("Venue booking overlaps: "+other.get("title")); e.set("venue",v.id()); }
        r.set("status",approve?"approved":"rejected").set("reason",reason); save();
    }
    public synchronized void registrationSwitch(String id,boolean open) throws IOException { Record e=event(id); owner(e); if(open) { if(!List.of("approved","closed").contains(e.get("status"))||e.get("venue").isBlank()) throw new IllegalStateException("Manager approval and confirmed venue required"); if(!date(e.get("deadline")).isAfter(LocalDateTime.now())) throw new IllegalStateException("Registration deadline passed"); if(e.number("capacity")>get("venue",e.get("venue")).number("capacity")) throw new IllegalStateException("Venue too small"); e.set("status","open"); } else { if(!e.get("status").equals("open")) throw new IllegalStateException("Registration is not open"); e.set("status","closed"); } save(); }
    public synchronized Record register(String eventId) throws IOException { role(Role.PARTICIPANT); Record e=event(eventId); if(!e.get("status").equals("open")||!date(e.get("deadline")).isAfter(LocalDateTime.now())) throw new IllegalStateException("Registration closed"); for(Record r:all("registration")) if(r.get("event").equals(eventId)&&r.get("participant").equals(current.id())) throw new IllegalStateException("Already registered for this event"); if(activeRegistrations(eventId)>=e.number("capacity")) throw new IllegalStateException("Event full"); Record r=new Record("registration").set("event",eventId).set("participant",current.id()).set("status","registered").set("payment",e.amount("fee")>0?"pending":"not_required").set("attended",false).set("confirmation",UUID.randomUUID().toString().substring(0,8).toUpperCase()); store.add(r); save(); return r; }
    public int activeRegistrations(String eventId) { int count=0; for(Record r:all("registration")) if(r.get("event").equals(eventId)&&r.get("status").equals("registered")) count++; return count; }
    public synchronized void withdraw(String id) throws IOException { role(Role.PARTICIPANT); Record r=registration(id),e=event(r.get("event")); if(!r.get("participant").equals(current.id())||!r.get("status").equals("registered")) throw new IllegalStateException("Registration not available"); if(!date(e.get("start")).isAfter(LocalDateTime.now())) throw new IllegalStateException("Event already started"); r.set("status","withdrawn"); if(r.get("payment").equals("verified")&&LocalDateTime.now().isBefore(date(e.get("start")).minusHours(get("policy",e.get("policy")).number("refundHours")))) { store.add(new Record("refund").set("registration",id).set("amount",e.get("fee")).set("status","pending").set("reason","")); r.set("payment","refund_pending"); } save(); }
    public synchronized void submitPayment(String registrationId,String amount,String reference) throws IOException { role(Role.PARTICIPANT); Record r=registration(registrationId); if(!r.get("participant").equals(current.id())||!r.get("status").equals("registered")||!List.of("pending","rejected").contains(r.get("payment"))) throw new IllegalStateException("Payment not available"); if(money(amount)!=event(r.get("event")).amount("fee")) throw new IllegalArgumentException("Amount must match event fee"); store.add(new Record("payment").set("registration",registrationId).set("participant",current.id()).set("amount",money(amount)).set("reference",required(reference,"Reference")).set("status","pending").set("reason","")); r.set("payment","submitted"); save(); }
    public synchronized void reviewPayment(String id,boolean approve,String reason) throws IOException { role(Role.FINANCE_OFFICER); Record p=get("payment",id),r=registration(p.get("registration")); if(!p.get("status").equals("pending")||!r.get("status").equals("registered")) throw new IllegalStateException("Payment cannot be reviewed"); p.set("status",approve?"verified":"rejected").set("reason",reason); r.set("payment",approve?"verified":"rejected"); save(); }
    public synchronized void processRefund(String id,boolean paid,String reason) throws IOException { role(Role.FINANCE_OFFICER); Record f=get("refund",id); if(!f.get("status").equals("pending")) throw new IllegalStateException("Refund already processed"); f.set("status",paid?"paid":"rejected").set("reason",reason); registration(f.get("registration")).set("payment",paid?"refunded":"verified"); save(); }
    public synchronized void setFee(String eventId,String amount) throws IOException { role(Role.FINANCE_OFFICER); Record e=event(eventId); for(Record r:all("registration")) if(r.get("event").equals(eventId)) throw new IllegalStateException("Fee locked after the first registration"); if(List.of("open","closed","completed","cancelled").contains(e.get("status"))) throw new IllegalStateException("Fee locked for this event"); e.set("fee",money(amount)); save(); }
    public synchronized void attendance(String id,boolean attended) throws IOException { Record r=registration(id),e=event(r.get("event")); owner(e); if(!r.get("status").equals("registered")||List.of("cancelled","rejected").contains(e.get("status"))||date(e.get("start")).isAfter(LocalDateTime.now())) throw new IllegalStateException("Attendance can be recorded for active events after they start"); r.set("attended",attended); save(); }
    public synchronized void update(String eventId,String message) throws IOException { Record e=event(eventId); owner(e); store.add(new Record("update").set("event",eventId).set("message",required(message,"Message")).set("date",LocalDateTime.now())); save(); }
    public synchronized void feedback(String eventId,String rating,String comment) throws IOException { role(Role.PARTICIPANT); int score=positive(rating,"Rating"); if(score>5) throw new IllegalArgumentException("Rating is 1 to 5"); boolean attended=false; for(Record r:all("registration")) if(r.get("event").equals(eventId)&&r.get("participant").equals(current.id())&&r.get("attended").equals("true")) attended=true; if(!attended) throw new IllegalStateException("Only attendees can leave feedback"); for(Record f:all("feedback")) if(f.get("event").equals(eventId)&&f.get("participant").equals(current.id())) throw new IllegalStateException("Feedback already submitted"); store.add(new Record("feedback").set("event",eventId).set("participant",current.id()).set("rating",score).set("comment",required(comment,"Comment"))); save(); }
}
