package edu.apu.cevms.roles.venue;

import edu.apu.cevms.*;
import edu.apu.cevms.Record;
import java.io.IOException;
import java.time.LocalDateTime;
import java.util.*;

/** Actions owned by the venue role. Shared records and login come from SharedDataService. */
public final class VenueOfficerService extends SharedDataService {
    public VenueOfficerService(SharedDataService shared) { super(shared); }
    public synchronized void venue(String id,String name,String capacity,String location,String facilities,boolean active) throws IOException { role(Role.VENUE_OFFICER); Record v=id.isBlank()?new Record("venue"):get("venue",id); int cap=positive(capacity,"Capacity"); for(Record e:all("event")) if(e.get("venue").equals(v.id())&&List.of("submitted","approved","open","closed").contains(e.get("status"))) { if(!active) throw new IllegalStateException("Venue has an active booking"); if(cap<e.number("capacity")) throw new IllegalStateException("Venue capacity is below a booked event"); } v.set("name",required(name,"Name")).set("capacity",cap).set("location",required(location,"Location")).set("facilities",facilities).set("active",active); if(id.isBlank()) store.add(v); save(); }
    public synchronized void reviewVenue(String id,boolean approve,String reason) throws IOException {
        role(Role.VENUE_OFFICER); Record r=get("request",id); if(!r.get("status").equals("pending")) throw new IllegalStateException("Request already reviewed"); Record e=event(r.get("event")),v=get("venue",r.get("venue"));
        if(approve) { if(!v.get("active").equals("true")||v.number("capacity")<e.number("capacity")) throw new IllegalStateException("Venue unavailable or too small"); if(!List.of("submitted","approved").contains(e.get("status"))) throw new IllegalStateException("Event not submitted/approved"); if(!e.get("venue").isBlank()) throw new IllegalStateException("Event already has a venue"); for(Record other:all("event")) if(!other.id().equals(e.id())&&other.get("venue").equals(v.id())&&!List.of("rejected","cancelled").contains(other.get("status"))&&date(e.get("start")).isBefore(date(other.get("end")))&&date(other.get("start")).isBefore(date(e.get("end")))) throw new IllegalStateException("Venue booking overlaps: "+other.get("title")); e.set("venue",v.id()); }
        r.set("status",approve?"approved":"rejected").set("reason",reason); save();
    }
}
