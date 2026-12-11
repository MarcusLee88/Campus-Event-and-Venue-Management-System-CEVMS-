package edu.apu.cevms;

import java.nio.file.*;
import java.time.LocalDateTime;
import java.util.*;

/** Run with: java -cp build/classes edu.apu.cevms.WorkflowTest */
public class WorkflowTest {
    private static void expectFailure(Runnable step) { try { step.run(); throw new AssertionError("Expected action to be rejected"); } catch(IllegalArgumentException|IllegalStateException expected) { } }
    private interface Checked { void run() throws Exception; }
    private static void fail(Checked step) { try { step.run(); throw new AssertionError("Expected action to be rejected"); } catch(IllegalArgumentException|IllegalStateException expected) { } catch(Exception e) { throw new RuntimeException(e); } }
    public static void main(String[] args) throws Exception {
        Path dir=Files.createTempDirectory("cevms-test-"); Path file=dir.resolve("cevms.txt"); EventService s=new EventService(file);
        Path starter=dir.resolve("starter.txt"); Files.copy(Path.of("data","cevms.txt"),starter); EventService sample=new EventService(starter);
        if(sample.all("category").size()!=5 || sample.all("policy").size()!=1) throw new AssertionError("Starter text file did not load");
        s.createUser("Manager","manager@apu.edu.my","manager123".toCharArray(),Role.EVENT_MANAGER);
        s.login("manager@apu.edu.my","manager123".toCharArray());
        Record organiser=s.createUser("Organiser","organiser@apu.edu.my","organiser123".toCharArray(),Role.EVENT_ORGANISER);
        Record officer=s.createUser("Venue","venue@apu.edu.my","venue12345".toCharArray(),Role.VENUE_OFFICER);
        Record finance=s.createUser("Finance","finance@apu.edu.my","finance123".toCharArray(),Role.FINANCE_OFFICER);
        s.createUser("Student","student@apu.edu.my","student123".toCharArray(),Role.PARTICIPANT);
        s.createUser("Student Two","student2@apu.edu.my","student234".toCharArray(),Role.PARTICIPANT);
        s.createUser("Student Three","student3@apu.edu.my","student345".toCharArray(),Role.PARTICIPANT);
        String cat=s.all("category").get(0).id(), policy=s.all("policy").get(0).id();
        s.logout();s.login("venue@apu.edu.my","venue12345".toCharArray());s.venue("","Auditorium","100","Block A","Projector",true);String venue=s.all("venue").get(0).id();
        LocalDateTime start=LocalDateTime.now().plusDays(10).withSecond(0).withNano(0);
        Map<String,String> data=new HashMap<>();data.put("title","Career Talk");data.put("description","Guest speakers");data.put("category",cat);data.put("policy",policy);data.put("start",start.toString());data.put("end",start.plusHours(2).toString());data.put("deadline",start.minusHours(1).toString());data.put("capacity","2");data.put("fee","15.00");
        s.logout();s.login("organiser@apu.edu.my","organiser123".toCharArray());Record event=s.createEvent(data);s.submit(event.id());s.requestVenue(event.id(),venue);
        Record conflict=s.createEvent(data);s.submit(conflict.id());s.requestVenue(conflict.id(),venue);
        fail(()->s.registrationSwitch(event.id(),true));
        s.logout();s.login("venue@apu.edu.my","venue12345".toCharArray());s.reviewVenue(s.all("request").get(0).id(),true,"");
        fail(()->s.reviewVenue(s.all("request").get(1).id(),true,""));
        s.logout();s.login("manager@apu.edu.my","manager123".toCharArray());s.reviewEvent(event.id(),true,"Approved");
        s.logout();s.login("organiser@apu.edu.my","organiser123".toCharArray());s.registrationSwitch(event.id(),true);
        s.logout();s.login("student@apu.edu.my","student123".toCharArray());Record registration=s.register(event.id());fail(()->s.register(event.id()));s.submitPayment(registration.id(),"15","BANK-001");
        s.logout();s.login("student2@apu.edu.my","student234".toCharArray());Record second=s.register(event.id());
        s.logout();s.login("student3@apu.edu.my","student345".toCharArray());fail(()->s.register(event.id()));
        s.logout();s.login("finance@apu.edu.my","finance123".toCharArray());s.reviewPayment(s.all("payment").get(0).id(),true,"");
        s.logout();s.login("student@apu.edu.my","student123".toCharArray());s.withdraw(registration.id());
        if(s.all("refund").size()!=1) throw new AssertionError("Eligible refund missing");
        s.logout();s.login("student3@apu.edu.my","student345".toCharArray());s.register(event.id());
        s.logout();s.login("finance@apu.edu.my","finance123".toCharArray());s.processRefund(s.all("refund").get(0).id(),true,"Transferred");
        event.set("start",LocalDateTime.now().minusHours(2));
        s.logout();s.login("organiser@apu.edu.my","organiser123".toCharArray());s.attendance(second.id(),true);
        s.logout();s.login("student2@apu.edu.my","student234".toCharArray());s.feedback(event.id(),"5","Excellent event");
        EventService reopened=new EventService(file);if(!reopened.get("registration",registration.id()).get("payment").equals("refunded")||reopened.all("feedback").size()!=1) throw new AssertionError("Changes not persisted");
        System.out.println("Workflow and text persistence tests passed");
    }
}
