package edu.apu.cevms.roles.manager;

import edu.apu.cevms.*;
import edu.apu.cevms.Record;
import java.io.IOException;
import java.time.LocalDateTime;
import java.util.*;

/** Actions owned by the manager role. Shared records and login come from SharedDataService. */
public final class EventManagerService extends SharedDataService {
    public EventManagerService(SharedDataService shared) { super(shared); }
    public synchronized void account(String id,Role role,boolean active) throws IOException { role(Role.EVENT_MANAGER); Record r=get("user",id); if(r.id().equals(current().id())&&(!active||role!=Role.EVENT_MANAGER)) throw new IllegalArgumentException("Cannot remove your own manager access"); r.set("role",role).set("active",active); save(); }
    public synchronized void category(String name) throws IOException { role(Role.EVENT_MANAGER); name=required(name,"Category"); for(Record r:all("category")) if(r.get("name").equalsIgnoreCase(name)) throw new IllegalArgumentException("Category already exists"); store.add(new Record("category").set("name",name).set("active",true)); save(); }
    public synchronized void policy(String name,String cap,String hours) throws IOException { role(Role.EVENT_MANAGER); store.add(new Record("policy").set("name",required(name,"Policy")).set("capacity",positive(cap,"Capacity")).set("refundHours",nonnegative(hours,"Refund hours"))); save(); }
    public synchronized void reviewEvent(String id,boolean approve,String remarks) throws IOException { role(Role.EVENT_MANAGER); Record e=event(id); if(!e.get("status").equals("submitted")) throw new IllegalStateException("Only submitted events can be reviewed"); if(!approve) { releaseVenue(e); e.set("status","rejected"); } else e.set("status","approved"); e.set("remarks",remarks); save(); }
    private void releaseVenue(Record e) { e.set("venue",""); for(Record r:all("request")) if(r.get("event").equals(e.id())&&r.get("status").equals("approved")) r.set("status","rejected").set("reason","Event rejected"); }
    public synchronized void cancelEvent(String id,String reason) throws IOException { role(Role.EVENT_MANAGER); Record e=event(id); if(List.of("cancelled","completed").contains(e.get("status"))) throw new IllegalStateException("Event already ended"); e.set("status","cancelled").set("remarks",required(reason,"Reason")); releaseVenue(e); for(Record r:all("registration")) if(r.get("event").equals(id)&&r.get("payment").equals("verified")) { store.add(new Record("refund").set("registration",r.id()).set("amount",e.get("fee")).set("status","pending").set("reason","Event cancelled")); r.set("payment","refund_pending"); } save(); }
}
