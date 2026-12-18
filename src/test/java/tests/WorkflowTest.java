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
        Path dir=Files.createTempDirectory("cevms-test-"); Path file=dir.resolve("cevms.txt");
        Path oldFile = dir.resolve("confirmations.txt");
        TextStore oldStore = new TextStore(oldFile);
        for (String code : new String[]{"BCAF10DE", "CF01", "CF02"}) {
            Record row = oldStore.newRecord("registration");
            row.set("confirmation", code);
            row.set("comment", "tab\tplus+equals=\n");
            oldStore.add(row);
        }
        oldStore.save();
        TextStore legacyStore = new TextStore(oldFile);
        Record original = legacyStore.find("registration", "RG01");
        if (!original.get("confirmation").equals("BCAF10DE")
                || !original.get("comment").equals("tab\tplus+equals=\n")
                || !legacyStore.nextConfirmation().equals("CF03")) {
            throw new AssertionError("Old confirmations and escaped text must survive");
        }
        SharedDataService first=new SharedDataService(file);
        if(!first.all("policy").get(0).id().equals("SP01"))
            throw new AssertionError("Standard policy should be SP01");
        if(!first.all("category").get(0).id().equals("AC01")
                || !first.all("category").get(1).id().equals("SP01"))
            throw new AssertionError("Category IDs should follow their names");
        Path starter=dir.resolve("starter.txt"); Files.copy(Path.of("data","starter.txt"),starter); SharedDataService sample=new SharedDataService(starter);
        for (String type : List.of("category", "policy")) {
            for (Record expected : first.all(type)) {
                Record actual = sample.get(type, expected.id());
                for (String field : expected.fieldNames()) {
                    if (!actual.get(field).equals(expected.get(field))) throw new AssertionError(field);
                }
                if (!actual.fieldNames().equals(expected.fieldNames())) {
                    throw new AssertionError("Unexpected starter " + type + " " + expected.id());
                }
            }
        }
        // Every signup starts as Participant. A test-only data setup promotes the first manager.
        Record manager=new AuthenticationService(first).signup("Manager","manager@apu.edu.my","manager123".toCharArray());
        if(!manager.get("role").equals("PARTICIPANT")) throw new AssertionError("Signup must start as Participant");
        if(!manager.id().equals("US01") || !manager.get("roleId").equals("PA01"))
            throw new AssertionError("First account ID should be US01 and role ID PA01");
        TextStore seed=new TextStore(file);
        Record managerRow = seed.find("user", manager.id());
        managerRow.set("role", Role.EVENT_MANAGER);
        managerRow.set("roleId", "EM01");
        seed.save();
        SharedDataService s=new SharedDataService(file);
        new AuthenticationService(s).login("manager@apu.edu.my","manager123".toCharArray());
        Record organiser=new AuthenticationService(s).signup("Organiser","organiser@apu.edu.my","organiser123".toCharArray());
        Record officer=new AuthenticationService(s).signup("Venue","venue@apu.edu.my","venue12345".toCharArray());
        Record finance=new AuthenticationService(s).signup("Finance","finance@apu.edu.my","finance123".toCharArray());
        new AuthenticationService(s).signup("Student","student@apu.edu.my","student123".toCharArray());
        new AuthenticationService(s).signup("Student Two","student2@apu.edu.my","student234".toCharArray());
        new AuthenticationService(s).signup("Student Three","student3@apu.edu.my","student345".toCharArray());
        Record secondManager=new AuthenticationService(s).signup("Second Manager","manager2@apu.edu.my","manager234".toCharArray());
        EventManagerService managerActions=new EventManagerService(s);
        managerActions.account(organiser.id(), organiser.get("name"), organiser.get("email"), Role.EVENT_ORGANISER, "", true);
        managerActions.account(officer.id(), officer.get("name"), officer.get("email"), Role.VENUE_OFFICER, "", true);
        managerActions.account(finance.id(), finance.get("name"), finance.get("email"), Role.FINANCE_OFFICER, "", true);
        managerActions.account(secondManager.id(), secondManager.get("name"), secondManager.get("email"), Role.EVENT_MANAGER, "", true);
        if(!organiser.get("roleId").equals("EO01") || !officer.get("roleId").equals("VO01")
                || !finance.get("roleId").equals("FO01"))
            throw new AssertionError("Staff role IDs were not assigned");
        if(!secondManager.get("role").equals("EVENT_MANAGER")
                || !secondManager.get("roleId").equals("EM02"))
            throw new AssertionError("Manager promotion failed");
        String cat=s.all("category").get(0).id(), policy=s.all("policy").get(0).id();
        // A venue request must be reviewed without overlapping another booking.
        s.logout();new AuthenticationService(s).login("venue@apu.edu.my","venue12345".toCharArray());new VenueOfficerService(s).venue("","Auditorium","100","Block A","Projector",true);String venue=s.all("venue").get(0).id();
        if(!venue.equals("VE01")) throw new AssertionError("Venue ID should be VE01");
        LocalDateTime start=LocalDateTime.now().plusDays(10).withSecond(0).withNano(0);
        eventorganiser.EventDetails data = new eventorganiser.EventDetails();
        data.title = "Career Talk";
        data.description = "Guest speakers";
        data.category = cat;
        data.policy = policy;
        data.start = start.toString();
        data.end = start.plusHours(2).toString();
        data.deadline = start.minusHours(1).toString();
        data.capacity = "2";
        data.fee = "15.00";
        s.logout();new AuthenticationService(s).login("organiser@apu.edu.my","organiser123".toCharArray());Record event=new EventOrganiserService(s).createEvent(data);new EventOrganiserService(s).submit(event.id());new EventOrganiserService(s).requestVenue(event.id(),venue);
        if(!event.id().equals("EV01") || !s.all("request").get(0).id().equals("VR01"))
            throw new AssertionError("Event/request IDs should be sequential");
        Record conflict=new EventOrganiserService(s).createEvent(data);new EventOrganiserService(s).submit(conflict.id());new EventOrganiserService(s).requestVenue(conflict.id(),venue);
        fail(()->new EventOrganiserService(s).registrationSwitch(event.id(),true));
        s.logout();new AuthenticationService(s).login("venue@apu.edu.my","venue12345".toCharArray());new VenueOfficerService(s).reviewVenue(s.all("request").get(0).id(),true,"");
        fail(()->new VenueOfficerService(s).reviewVenue(s.all("request").get(1).id(),true,""));
        s.logout();new AuthenticationService(s).login("manager@apu.edu.my","manager123".toCharArray());new EventManagerService(s).reviewEvent(event.id(),true,"Approved");
        s.logout();new AuthenticationService(s).login("organiser@apu.edu.my","organiser123".toCharArray());new EventOrganiserService(s).registrationSwitch(event.id(),true);
        // Registration, payment, refund, attendance, and feedback cross role boundaries.
        s.logout();new AuthenticationService(s).login("student@apu.edu.my","student123".toCharArray());Record registration=new ParticipantService(s).register(event.id());fail(()->new ParticipantService(s).register(event.id()));new ParticipantService(s).submitPayment(registration.id(),"15","BANK-001");
        if(!registration.id().equals("RG01") || !s.all("payment").get(0).id().equals("PY01"))
            throw new AssertionError("Registration/payment IDs should be sequential");
        s.logout();new AuthenticationService(s).login("student2@apu.edu.my","student234".toCharArray());Record second=new ParticipantService(s).register(event.id());
        if (!registration.get("confirmation").equals("CF01") || !second.get("confirmation").equals("CF02")) {
            throw new AssertionError("Expected separate sequential confirmation codes");
        }
        s.logout();new AuthenticationService(s).login("student3@apu.edu.my","student345".toCharArray());fail(()->new ParticipantService(s).register(event.id()));
        s.logout();new AuthenticationService(s).login("finance@apu.edu.my","finance123".toCharArray());new FinanceOfficerService(s).reviewPayment(s.all("payment").get(0).id(),true,"");
        s.logout();new AuthenticationService(s).login("student@apu.edu.my","student123".toCharArray());new ParticipantService(s).withdraw(registration.id());
        if(s.all("refund").size()!=1) throw new AssertionError("Eligible refund missing");
        if(!s.all("refund").get(0).id().equals("RF01")) throw new AssertionError("Refund ID should be RF01");
        s.logout();new AuthenticationService(s).login("student3@apu.edu.my","student345".toCharArray());new ParticipantService(s).register(event.id());
        s.logout();new AuthenticationService(s).login("finance@apu.edu.my","finance123".toCharArray());new FinanceOfficerService(s).processRefund(s.all("refund").get(0).id(),true,"Transferred");
        event.set("start",LocalDateTime.now().minusHours(2));
        s.logout();new AuthenticationService(s).login("organiser@apu.edu.my","organiser123".toCharArray());new EventOrganiserService(s).attendance(second.id(),true);
        new EventOrganiserService(s).update(event.id(),"Event completed");
        if(!s.all("update").get(0).id().equals("UP01")) throw new AssertionError("Update ID should be UP01");
        s.logout();new AuthenticationService(s).login("student2@apu.edu.my","student234".toCharArray());new ParticipantService(s).feedback(event.id(),"5","Excellent event");
        if(!s.all("feedback").get(0).id().equals("FB01")) throw new AssertionError("Feedback ID should be FB01");
        SharedDataService reopened=new SharedDataService(file);if(!reopened.get("registration",registration.id()).get("payment").equals("refunded")||reopened.all("feedback").size()!=1) throw new AssertionError("Changes not persisted");
        List<String> savedLines = Files.readAllLines(file);
        int registrationHeading = savedLines.indexOf("# Registrations");
        if (registrationHeading < 0) throw new AssertionError("Registrations heading missing");
        int lineNumber = registrationHeading + 1;
        for (Record row : reopened.all("registration")) {
            String prefix = "registration\t" + row.id() + "\t";
            if (!savedLines.get(lineNumber).startsWith(prefix)) {
                throw new AssertionError("Registration " + row.id() + " is outside its group");
            }
            lineNumber++;
        }
        checkParticipantProfile(file);
        checkManagedAccount(file);
        checkStaffProfile(file, "manager@apu.edu.my", "manager123", Role.EVENT_MANAGER);
        checkStaffProfile(file, "organiser@apu.edu.my", "organiser123", Role.EVENT_ORGANISER);
        checkStaffProfile(file, "venue@apu.edu.my", "venue12345", Role.VENUE_OFFICER);
        checkStaffProfile(file, "finance@apu.edu.my", "finance123", Role.FINANCE_OFFICER);
        System.out.println("Workflow and text persistence tests passed");
    }

    private static void checkParticipantProfile(Path file) throws Exception {
        SharedDataService data = new SharedDataService(file);
        AuthenticationService auth = new AuthenticationService(data);
        fail(() -> auth.changePhone("0123456789"));
        fail(() -> auth.changeName("Another Name"));
        Account student = auth.login("student@apu.edu.my", "student123".toCharArray());
        fail(() -> auth.changeName("   "));
        auth.changeName("  Updated Student  ");
        auth.changePhone(" 0123456789 ");
        fail(() -> auth.changePassword("wrong123".toCharArray(),
                "newstudent123".toCharArray(), "newstudent123".toCharArray()));
        fail(() -> auth.changePassword("student123".toCharArray(),
                "short".toCharArray(), "short".toCharArray()));
        fail(() -> auth.changePassword("student123".toCharArray(),
                "newstudent123".toCharArray(), "different123".toCharArray()));
        auth.changePassword("student123".toCharArray(),
                "newstudent123".toCharArray(), "newstudent123".toCharArray());

        SharedDataService reopened = new SharedDataService(file);
        AuthenticationService savedAuth = new AuthenticationService(reopened);
        fail(() -> savedAuth.login("student@apu.edu.my", "student123".toCharArray()));
        Account savedStudent = savedAuth.login("student@apu.edu.my", "newstudent123".toCharArray());
        if (!savedStudent.id().equals(student.id()) || !savedStudent.name().equals("Updated Student")
                || !savedStudent.data().get("phone").equals("0123456789")) {
            throw new AssertionError("Participant profile changes did not persist correctly");
        }
    }

    private static void checkManagedAccount(Path file) throws Exception {
        SharedDataService data = new SharedDataService(file);
        AuthenticationService auth = new AuthenticationService(data);
        Account manager = auth.login("manager@apu.edu.my", "manager123".toCharArray());
        Record user = auth.signup("Demo User", "demo@apu.edu.my", "demoPass123".toCharArray());
        EventManagerService accounts = new EventManagerService(data);
        fail(() -> accounts.account(manager.id(), "Manager", "manager@apu.edu.my", Role.EVENT_MANAGER, "EM01", false));
        fail(() -> accounts.account(manager.id(), "Manager", "manager@apu.edu.my", Role.PARTICIPANT, "", true));
        fail(() -> accounts.account(user.id(), "Demo User", "MANAGER@apu.edu.my", Role.FINANCE_OFFICER, "FO07", true));
        fail(() -> accounts.account(user.id(), "Demo User", "demo@apu.edu.my", Role.FINANCE_OFFICER, "FO01", true));
        fail(() -> accounts.account(user.id(), "Demo User", "demo@apu.edu.my", Role.FINANCE_OFFICER, "PA07", true));
        accounts.account(user.id(), " Updated Demo ", "UPDATED@apu.edu.my", Role.FINANCE_OFFICER, "fo7", false);

        SharedDataService reopened = new SharedDataService(file);
        Record saved = reopened.get("user", user.id());
        if (!saved.get("name").equals("Updated Demo") || !saved.get("email").equals("updated@apu.edu.my")
                || !saved.get("role").equals("FINANCE_OFFICER") || !saved.get("roleId").equals("FO07")
                || !saved.get("active").equals("false")) {
            throw new AssertionError("Managed account changes did not persist");
        }
        AuthenticationService savedAuth = new AuthenticationService(reopened);
        fail(() -> savedAuth.login("updated@apu.edu.my", "demoPass123".toCharArray()));
        savedAuth.login("manager@apu.edu.my", "manager123".toCharArray());
        new EventManagerService(reopened).account(user.id(), saved.get("name"), saved.get("email"),
                Role.FINANCE_OFFICER, saved.get("roleId"), true);
        fail(() -> savedAuth.login("demo@apu.edu.my", "demoPass123".toCharArray()));
        Account updated = savedAuth.login("updated@apu.edu.my", "demoPass123".toCharArray());
        if (!updated.id().equals(user.id()) || updated.role() != Role.FINANCE_OFFICER) {
            throw new AssertionError("Updated login did not open the assigned role");
        }

        fail(() -> savedAuth.resetPassword(user.id(), "resetPass123".toCharArray(), "resetPass123".toCharArray()));
        savedAuth.login("manager@apu.edu.my", "manager123".toCharArray());
        fail(() -> savedAuth.resetPassword(user.id(), "short".toCharArray(), "short".toCharArray()));
        fail(() -> savedAuth.resetPassword(user.id(), "resetPass123".toCharArray(), "different123".toCharArray()));
        savedAuth.resetPassword(user.id(), "resetPass123".toCharArray(), "resetPass123".toCharArray());

        AuthenticationService resetAuth = new AuthenticationService(new SharedDataService(file));
        resetAuth.login("manager@apu.edu.my", "manager123".toCharArray());
        fail(() -> resetAuth.login("updated@apu.edu.my", "demoPass123".toCharArray()));
        Account resetUser = resetAuth.login("updated@apu.edu.my", "resetPass123".toCharArray());
        if (!resetUser.id().equals(user.id())) {
            throw new AssertionError("Password reset did not apply to the selected account");
        }
    }

    private static void checkStaffProfile(Path file, String email, String password, Role role)
            throws Exception {
        AuthenticationService auth = new AuthenticationService(new SharedDataService(file));
        Account user = auth.login(email, password.toCharArray());
        String newName = "Updated " + user.name();
        auth.changeName(newName);
        auth.changePhone("0123456789");
        auth.changePassword(password.toCharArray(), "newPass123".toCharArray(), "newPass123".toCharArray());

        AuthenticationService savedAuth = new AuthenticationService(new SharedDataService(file));
        fail(() -> savedAuth.login(email, password.toCharArray()));
        Account savedUser = savedAuth.login(email, "newPass123".toCharArray());
        if (!savedUser.id().equals(user.id()) || savedUser.role() != role
                || !savedUser.name().equals(newName)
                || !savedUser.data().get("phone").equals("0123456789")) {
            throw new AssertionError("Profile changes did not persist for " + role.label());
        }
    }
}
