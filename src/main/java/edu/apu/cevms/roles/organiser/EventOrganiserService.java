package edu.apu.cevms.roles.organiser;

import edu.apu.cevms.*;
import edu.apu.cevms.Record;
import java.io.IOException;
import java.time.LocalDateTime;
import java.util.*;

/** Actions owned by the organiser role. Shared records and login come from SharedDataService. */
public final class EventOrganiserService extends SharedDataService {
    public EventOrganiserService(SharedDataService shared) { super(shared); }
    public synchronized Record createEvent(Map<String,String> f) throws IOException {
        role(Role.EVENT_ORGANISER); String title=required(f.get("title"),"Title"); get("category",required(f.get("category"),"Category ID")); get("policy",required(f.get("policy"),"Policy ID"));
        LocalDateTime start=date(f.get("start")), end=date(f.get("end")), deadline=date(f.get("deadline"));
        if(!end.isAfter(start)||deadline.isAfter(start)||!start.isAfter(LocalDateTime.now())) throw new IllegalArgumentException("Use a future start, end after start, and registration deadline no later than start");
        int cap=positive(f.get("capacity"),"Capacity"); if(cap>get("policy",f.get("policy")).number("capacity")) throw new IllegalArgumentException("Capacity exceeds policy limit");
        Record r=new Record("event").set("organiser",current().id()).set("title",title).set("description",f.getOrDefault("description","")).set("category",f.get("category")).set("policy",f.get("policy")).set("start",start).set("end",end).set("deadline",deadline).set("capacity",cap).set("fee",money(f.get("fee"))).set("status","draft").set("remarks","").set("venue",""); store.add(r); save(); return r;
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
    public synchronized void requestVenue(String eventId,String venueId) throws IOException { Record e=event(eventId); owner(e); Record v=get("venue",venueId); if(!v.get("active").equals("true")) throw new IllegalStateException("Venue inactive"); if(!List.of("submitted","approved").contains(e.get("status"))) throw new IllegalStateException("Submit the proposal first"); if(!e.get("venue").isBlank()) throw new IllegalStateException("Venue already confirmed"); for(Record r:all("request")) if(r.get("event").equals(eventId)&&r.get("status").equals("pending")) throw new IllegalStateException("A venue request is pending"); store.add(new Record("request").set("event",eventId).set("venue",venueId).set("organiser",current().id()).set("status","pending").set("reason","")); save(); }
    public synchronized void registrationSwitch(String id,boolean open) throws IOException { Record e=event(id); owner(e); if(open) { if(!List.of("approved","closed").contains(e.get("status"))||e.get("venue").isBlank()) throw new IllegalStateException("Manager approval and confirmed venue required"); if(!date(e.get("deadline")).isAfter(LocalDateTime.now())) throw new IllegalStateException("Registration deadline passed"); if(e.number("capacity")>get("venue",e.get("venue")).number("capacity")) throw new IllegalStateException("Venue too small"); e.set("status","open"); } else { if(!e.get("status").equals("open")) throw new IllegalStateException("Registration is not open"); e.set("status","closed"); } save(); }
    public synchronized void attendance(String id,boolean attended) throws IOException { Record r=registration(id),e=event(r.get("event")); owner(e); if(!r.get("status").equals("registered")||List.of("cancelled","rejected").contains(e.get("status"))||date(e.get("start")).isAfter(LocalDateTime.now())) throw new IllegalStateException("Attendance can be recorded for active events after they start"); r.set("attended",attended); save(); }
    public synchronized void update(String eventId,String message) throws IOException { Record e=event(eventId); owner(e); store.add(new Record("update").set("event",eventId).set("message",required(message,"Message")).set("date",LocalDateTime.now())); save(); }
}
