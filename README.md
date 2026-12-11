# Campus Event and Venue Management System (CEVMS)

Java Swing desktop application for the APU OODJ group assignment. This is a **NetBeans Ant project**, named **Campus Event and Venue Management System (CEVMS)**. There is no website URL: run the desktop program in NetBeans.

## Run in Apache NetBeans

In NetBeans, choose **File → Open Project** and select this folder (the folder containing `build.xml` and `nbproject`). It will show the familiar **Source Packages**, **Test Packages**, **Libraries**, and **Test Libraries** layout. Press **F6** to run the project. Java 17 or newer is required; no Maven or external libraries are needed. Alternatively, from this folder:

```sh
javac -d build/classes $(find src/main/java -name '*.java')
java -cp build/classes edu.apu.cevms.Main
```

Run from the project folder so `data/cevms.txt` is found. The file is created and updated automatically. Back it up before replacing or deleting it. The first account you create becomes Event Manager; its password must have at least eight characters. Sign in as that manager to create Organiser, Venue Officer, and Finance Officer accounts. Participants may create their own accounts on the sign-in screen.

## How the roles connect

1. An organiser creates a proposal, submits it, and requests a venue. Category and policy IDs are shown below the organiser's event table.
2. The Event Manager approves or rejects the submitted proposal with remarks. The Venue Officer approves a suitable venue request; overlapping bookings are refused.
3. The organiser opens registration only after both approvals. Participants find events by date, category, and availability, then register within the deadline and capacity limit. The confirmation code appears at registration and in My Registrations.
4. Participants submit a payment reference for paid events. Finance verifies or rejects it. After a qualifying withdrawal, Finance processes the queued refund. Organisers record attendance after the event starts, publish updates, and read feedback from their events.

Dates use `YYYY-MM-DDTHH:MM` in Malaysia local time, for example `2027-01-15T09:00`. Refund eligibility is controlled by the event's capacity/refund policy. A cancellation queues refunds for verified payments. This is a manual payment recording workflow; it does not transfer money.

All persistent records live in the readable UTF-8 [`data/cevms.txt`](data/cevms.txt) file. The program saves it by replacing one snapshot after each successful change. Passwords are stored as salted PBKDF2 hashes.

The five role areas are in separate source packages so each group member can own one:

| Group role | Source package | Main classes |
| --- | --- | --- |
| Event Manager | `edu.apu.cevms.roles.manager` | `EventManager`, `EventManagerDashboard`, `EventManagerService` |
| Event Organiser | `edu.apu.cevms.roles.organiser` | `EventOrganiser`, `EventOrganiserDashboard`, `EventOrganiserService` |
| Participant | `edu.apu.cevms.roles.participant` | `Participant`, `ParticipantDashboard`, `ParticipantService` |
| Venue Officer | `edu.apu.cevms.roles.venue` | `VenueOfficer`, `VenueOfficerDashboard`, `VenueOfficerService` |
| Finance Officer | `edu.apu.cevms.roles.finance` | `FinanceOfficer`, `FinanceOfficerDashboard`, `FinanceOfficerService` |

Shared code also has defined ownership. `auth/AuthenticationService` handles sign-in, account creation, and profiles. `TextStore` reads and writes the common `.txt` file, `SharedDataService` provides shared record access and validation, and `Record` is the common data type. `ui/RoleDashboard` provides shared Swing widgets only. `Main` starts the app and chooses the correct role dashboard. Each role service owns that role's business actions, while all five use the same records. `Account` and its five subclasses demonstrate abstraction, inheritance, overriding, and polymorphism.

To run the workflow test:

```sh
javac -d build/classes $(find src/main/java src/test/java -name '*.java')
java -cp build/classes edu.apu.cevms.WorkflowTest
```

The assignment report still needs your group members' names, IDs, intake code, individual contributions, screenshots from your own run, and GenAI declaration/prompt logs. The assignment labels AI usage as Yellow and requires your group to understand and substantially adapt AI-assisted output before submission.
