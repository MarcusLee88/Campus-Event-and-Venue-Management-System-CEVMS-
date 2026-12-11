package tests;

import login.AuthenticationService;
import shared.*;
import shared.Record;

import eventmanager.EventManagerService;
import eventorganiser.EventOrganiserService;
import participant.ParticipantService;
import venueofficer.VenueOfficerService;
import financeofficer.FinanceOfficerService;

import java.nio.file.*;
import java.time.LocalDateTime;
import java.util.*;

/** Run with: java -cp build/classes tests.WorkflowTest */
public class WorkflowTest {
    private static void expectFailure(Runnable step) { try { step.run(); throw new AssertionError("Expected action to be rejected"); } catch(IllegalArgumentException|IllegalStateException expected) { } }
    private interface Checked { void run() throws Exception; }
    private static void fail(Checked step) { try { step.run(); throw new AssertionError("Expected action to be rejected"); } catch(IllegalArgumentException|IllegalStateException expected) { } catch(Exception e) { throw new RuntimeException(e); } }
    public static void main(String[] args) throws Exception {
        Path dir=Files.createTempDirectory("cevms-test-"); Path file=dir.resolve("cevms.txt"); SharedDataService s=new SharedDataService(file);
        Path starter=dir.resolve("starter.txt"); Files.copy(Path.of("data","cevms.txt"),starter); SharedDataService sample=new SharedDataService(starter);
        if(sample.all("category").size()!=5 || sample.all("policy").size()!=1) throw new AssertionError("Starter text file did not load");
        // First create the manager and all five role accounts.
        new AuthenticationService(s).createUser("Manager","manager@apu.edu.my","manager123".toCharArray(),Role.EVENT_MANAGER);
        new AuthenticationService(s).login("manager@apu.edu.my","manager123".toCharArray());
        Record organiser=new AuthenticationService(s).createUser("Organiser","organiser@apu.edu.my","organiser123".toCharArray(),Role.EVENT_ORGANISER);
        Record officer=new AuthenticationService(s).createUser("Venue","venue@apu.edu.my","venue12345".toCharArray(),Role.VENUE_OFFICER);
        Record finance=new AuthenticationService(s).createUser("Finance","finance@apu.edu.my","finance123".toCharArray(),Role.FINANCE_OFFICER);
        new AuthenticationService(s).createUser("Student","student@apu.edu.my","student123".toCharArray(),Role.PARTICIPANT);
        new AuthenticationService(s).createUser("Student Two","student2@apu.edu.my","student234".toCharArray(),Role.PARTICIPANT);
        new AuthenticationService(s).createUser("Student Three","student3@apu.edu.my","student345".toCharArray(),Role.PARTICIPANT);
        String cat=s.all("category").get(0).id(), policy=s.all("policy").get(0).id();
        // A venue request must be reviewed without overlapping another booking.
        s.logout();new AuthenticationService(s).login("venue@apu.edu.my","venue12345".toCharArray());new VenueOfficerService(s).venue("","Auditorium","100","Block A","Projector",true);String venue=s.all("venue").get(0).id();
        LocalDateTime start=LocalDateTime.now().plusDays(10).withSecond(0).withNano(0);
        Map<String,String> data=new HashMap<>();data.put("title","Career Talk");data.put("description","Guest speakers");data.put("category",cat);data.put("policy",policy);data.put("start",start.toString());data.put("end",start.plusHours(2).toString());data.put("deadline",start.minusHours(1).toString());data.put("capacity","2");data.put("fee","15.00");
        s.logout();new AuthenticationService(s).login("organiser@apu.edu.my","organiser123".toCharArray());Record event=new EventOrganiserService(s).createEvent(data);new EventOrganiserService(s).submit(event.id());new EventOrganiserService(s).requestVenue(event.id(),venue);
        Record conflict=new EventOrganiserService(s).createEvent(data);new EventOrganiserService(s).submit(conflict.id());new EventOrganiserService(s).requestVenue(conflict.id(),venue);
        fail(()->new EventOrganiserService(s).registrationSwitch(event.id(),true));
        s.logout();new AuthenticationService(s).login("venue@apu.edu.my","venue12345".toCharArray());new VenueOfficerService(s).reviewVenue(s.all("request").get(0).id(),true,"");
        fail(()->new VenueOfficerService(s).reviewVenue(s.all("request").get(1).id(),true,""));
        s.logout();new AuthenticationService(s).login("manager@apu.edu.my","manager123".toCharArray());new EventManagerService(s).reviewEvent(event.id(),true,"Approved");
        s.logout();new AuthenticationService(s).login("organiser@apu.edu.my","organiser123".toCharArray());new EventOrganiserService(s).registrationSwitch(event.id(),true);
        // Registration, payment, refund, attendance, and feedback cross role boundaries.
        s.logout();new AuthenticationService(s).login("student@apu.edu.my","student123".toCharArray());Record registration=new ParticipantService(s).register(event.id());fail(()->new ParticipantService(s).register(event.id()));new ParticipantService(s).submitPayment(registration.id(),"15","BANK-001");
        s.logout();new AuthenticationService(s).login("student2@apu.edu.my","student234".toCharArray());Record second=new ParticipantService(s).register(event.id());
        s.logout();new AuthenticationService(s).login("student3@apu.edu.my","student345".toCharArray());fail(()->new ParticipantService(s).register(event.id()));
        s.logout();new AuthenticationService(s).login("finance@apu.edu.my","finance123".toCharArray());new FinanceOfficerService(s).reviewPayment(s.all("payment").get(0).id(),true,"");
        s.logout();new AuthenticationService(s).login("student@apu.edu.my","student123".toCharArray());new ParticipantService(s).withdraw(registration.id());
        if(s.all("refund").size()!=1) throw new AssertionError("Eligible refund missing");
        s.logout();new AuthenticationService(s).login("student3@apu.edu.my","student345".toCharArray());new ParticipantService(s).register(event.id());
        s.logout();new AuthenticationService(s).login("finance@apu.edu.my","finance123".toCharArray());new FinanceOfficerService(s).processRefund(s.all("refund").get(0).id(),true,"Transferred");
        event.set("start",LocalDateTime.now().minusHours(2));
        s.logout();new AuthenticationService(s).login("organiser@apu.edu.my","organiser123".toCharArray());new EventOrganiserService(s).attendance(second.id(),true);
        s.logout();new AuthenticationService(s).login("student2@apu.edu.my","student234".toCharArray());new ParticipantService(s).feedback(event.id(),"5","Excellent event");
        SharedDataService reopened=new SharedDataService(file);if(!reopened.get("registration",registration.id()).get("payment").equals("refunded")||reopened.all("feedback").size()!=1) throw new AssertionError("Changes not persisted");
        System.out.println("Workflow and text persistence tests passed");
    }
}
