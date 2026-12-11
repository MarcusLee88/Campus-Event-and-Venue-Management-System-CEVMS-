package edu.apu.cevms.roles.finance;

import edu.apu.cevms.*;
import edu.apu.cevms.Record;
import java.io.IOException;
import java.time.LocalDateTime;
import java.util.*;

/** Actions owned by the finance role. Shared records and login come from SharedDataService. */
public final class FinanceOfficerService extends SharedDataService {
    public FinanceOfficerService(SharedDataService shared) { super(shared); }
    public synchronized void reviewPayment(String id,boolean approve,String reason) throws IOException { role(Role.FINANCE_OFFICER); Record p=get("payment",id),r=registration(p.get("registration")); if(!p.get("status").equals("pending")||!r.get("status").equals("registered")) throw new IllegalStateException("Payment cannot be reviewed"); p.set("status",approve?"verified":"rejected").set("reason",reason); r.set("payment",approve?"verified":"rejected"); save(); }
    public synchronized void processRefund(String id,boolean paid,String reason) throws IOException { role(Role.FINANCE_OFFICER); Record f=get("refund",id); if(!f.get("status").equals("pending")) throw new IllegalStateException("Refund already processed"); f.set("status",paid?"paid":"rejected").set("reason",reason); registration(f.get("registration")).set("payment",paid?"refunded":"verified"); save(); }
    public synchronized void setFee(String eventId,String amount) throws IOException { role(Role.FINANCE_OFFICER); Record e=event(eventId); for(Record r:all("registration")) if(r.get("event").equals(eventId)) throw new IllegalStateException("Fee locked after the first registration"); if(List.of("open","closed","completed","cancelled").contains(e.get("status"))) throw new IllegalStateException("Fee locked for this event"); e.set("fee",money(amount)); save(); }
}
