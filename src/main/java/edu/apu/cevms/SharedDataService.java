package edu.apu.cevms;

import java.io.IOException;
import java.nio.file.Path;
import java.time.LocalDateTime;
import java.util.*;

/** Shared records, session state, and validation used by the five role services. */
public class SharedDataService {
    protected final TextStore store;
    private final SharedDataService root;
    private Account current;
    public SharedDataService(Path dataFile) throws IOException { root=this; store=new TextStore(dataFile); seed(); }
    protected SharedDataService(SharedDataService root) { this.root=root.root; store=root.store; }
    public Account current() { return root==this?current:root.current(); }
    protected void setCurrent(Account user) { root.current=user; }
    public boolean needsFirstManager() { return store.all("user").isEmpty(); }
    public List<Record> all(String type) { return store.all(type); }
    public Record get(String type,String id) { return store.find(type,id); }
    public void logout() { setCurrent(null); }
    private void seed() throws IOException {
        if(store.all("policy").isEmpty()) store.add(new Record("policy").set("name","Standard").set("capacity",500).set("refundHours",48));
        if(store.all("category").isEmpty()) for(String name:new String[]{"Academic","Sports","Culture","Technology","Community"}) store.add(new Record("category").set("name",name).set("active",true));
        store.save();
    }
    protected static String required(String value,String label) { if(value==null||value.isBlank()) throw new IllegalArgumentException(label+" is required"); return value.trim(); }
    protected static int positive(String value,String label) { try { int n=Integer.parseInt(value); if(n<=0) throw new NumberFormatException(); return n; } catch(NumberFormatException e) { throw new IllegalArgumentException(label+" must be a positive whole number"); } }
    protected static int nonnegative(String value,String label) { try { int n=Integer.parseInt(value); if(n<0) throw new NumberFormatException(); return n; } catch(NumberFormatException e) { throw new IllegalArgumentException(label+" must be zero or more"); } }
    protected static double money(String value) { try { double n=Double.parseDouble(value); if(!Double.isFinite(n)||n<0) throw new NumberFormatException(); return Math.round(n*100.0)/100.0; } catch(NumberFormatException e) { throw new IllegalArgumentException("Fee/amount must be zero or more"); } }
    protected static LocalDateTime date(String value) { try { return LocalDateTime.parse(value); } catch(Exception e) { throw new IllegalArgumentException("Use date and time format YYYY-MM-DDTHH:MM (for example 2027-01-15T09:00)"); } }
    protected void role(Role wanted) { Account user=current(); if(user==null||user.role()!=wanted||!user.data().get("active").equals("true")) throw new IllegalStateException(wanted.label()+" access required"); }
    protected void owner(Record event) { role(Role.EVENT_ORGANISER); if(!event.get("organiser").equals(current().id())) throw new IllegalStateException("This event belongs to another organiser"); }
    protected Record event(String id) { return get("event",id); }
    protected Record registration(String id) { return get("registration",id); }
    protected void save() throws IOException { store.save(); }

    public int activeRegistrations(String eventId) { int count=0; for(Record r:all("registration")) if(r.get("event").equals(eventId)&&r.get("status").equals("registered")) count++; return count; }
}
