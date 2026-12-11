# Campus Event and Venue Management System (CEVMS)

Java Swing desktop application for the APU OODJ group assignment. This is a **NetBeans Ant project**, named **Campus Event and Venue Management System (CEVMS)**. There is no website URL: run the desktop program in NetBeans.

## Version 2.0 interface

The interface uses only Java Swing and AWT. Shared `ui/Theme.java` paints rounded navigation, buttons, fields, cards, and dialogs with APU navy and red. `ui/RoleDashboard.java` supplies live summary cards, scrollable tables with wrapped text and status colours, and reusable forms. Each of the five role dashboards keeps its own pages and actions; the business services and text-file storage are unchanged.

## Run in Apache NetBeans

In NetBeans, choose **File → Open Project** and select this folder (the folder containing `build.xml` and `nbproject`). It will show the familiar **Source Packages**, **Test Packages**, **Libraries**, and **Test Libraries** layout. Choose **Run → Run Project** (or **Fn–F6** on some Macs). Java 17 or newer is required; no Maven or external libraries are needed. Alternatively, from this folder:

```sh
javac -d build/classes $(find src/main/java -name '*.java')
java -cp build/classes app.Main
```

Run from the project folder so `data/cevms.txt` is found. The file is created and updated automatically. Back it up before replacing or deleting it. Every account created on the sign-in screen starts as **Participant** and needs a password of at least eight characters. Only an Event Manager can change an account to another role, including Event Manager, on **Accounts**. The provided project data includes a manager account for initial access.

## How the roles connect

1. An organiser creates a proposal, submits it, and requests a venue. Category and policy IDs are shown below the organiser's event table.
2. The Event Manager approves or rejects the submitted proposal with remarks. The Venue Officer approves a suitable venue request; overlapping bookings are refused.
3. The organiser opens registration only after both approvals. Participants find events by date, category, and availability, then register within the deadline and capacity limit. The confirmation code appears at registration and in My Registrations.
4. Participants submit a payment reference for paid events. Finance verifies or rejects it. After a qualifying withdrawal, Finance processes the queued refund. Organisers record attendance after the event starts, publish updates, and read feedback from their events.

Dates use `YYYY-MM-DDTHH:MM` in Malaysia local time, for example `2027-01-15T09:00`. Refund eligibility is controlled by the event's capacity/refund policy. A cancellation queues refunds for verified payments. This is a manual payment recording workflow; it does not transfer money.

All persistent records live in the readable UTF-8 [`data/cevms.txt`](data/cevms.txt) file. The program saves it by replacing one snapshot after each successful change. Passwords are stored as salted PBKDF2 hashes.

Account record IDs use `US01`, `US02`, and so on. Each account also has a `roleId` such as `EM01` or `PA01`; changing a role changes its role ID while the `US` account ID stays the same. Policy and category IDs can share a code such as `SP01` because the text store looks up both the record type and ID. New records receive the next number for their type.

## Code map

Java package names cannot contain spaces. NetBeans shows these simple package names directly under **Source Packages**:

| Package | Files | Purpose |
| --- | --- | --- |
| `app` | `Main.java` | Starts the Swing application, shows login, and opens the signed-in role's dashboard. |
| `login` | `AuthenticationService.java` | Creates accounts, checks passwords, signs users in, and saves profile edits. |
| `shared` | `Account.java`, `Role.java` | Base account class, role names, and the factory that creates the correct role account. |
| `shared` | `Record.java`, `TextStore.java` | A text record and the reader/writer for `data/cevms.txt`. |
| `shared` | `SharedDataService.java` | Gives all role services the same records, signed-in account, validation helpers, and save operation. |
| `ui` | `LoginPanel.java`, `RoleDashboard.java`, `Theme.java` | Centred login form, shared dashboard controls, and APU colours, with no external UI library. |
| `eventmanager` | `EventManager.java`, `EventManagerDashboard.java`, `EventManagerService.java` | Manager identity/menu, pages, and rules for proposals, accounts, categories, policies, and cancellation. |
| `eventorganiser` | `EventOrganiser.java`, `EventOrganiserDashboard.java`, `EventOrganiserService.java` | Organiser identity/menu, pages, and rules for proposals, venues, registration, attendance, and updates. |
| `participant` | `Participant.java`, `ParticipantDashboard.java`, `ParticipantService.java` | Participant identity/menu, pages, and rules for registration, withdrawal, payment submission, and feedback. |
| `venueofficer` | `VenueOfficer.java`, `VenueOfficerDashboard.java`, `VenueOfficerService.java` | Venue Officer identity/menu, pages, and rules for venues, requests, and booking overlap checks. |
| `financeofficer` | `FinanceOfficer.java`, `FinanceOfficerDashboard.java`, `FinanceOfficerService.java` | Finance Officer identity/menu, pages, and rules for payment, refund, and fee changes. |
| `tests` under **Test Packages** | `WorkflowTest.java`, `UiLayoutTest.java` | Check the five-role workflow, text persistence, and text layout. |

Each role package has the same three-part pattern: the account class says which role and menu sections it has; the dashboard displays pages, statistics, and forms; the service checks business rules and saves changes. `Account` and its five subclasses demonstrate abstraction, inheritance, overriding, and polymorphism.

## How to read the code with the lecture materials

Start with `app/Main.java`: it creates the Swing window, handles sign-in, and selects a dashboard. Then read one role package, such as `participant`: its `Participant` class identifies the role, its `ParticipantDashboard` builds the screens, and its `ParticipantService` checks and saves actions. Read `shared/Record.java` and `shared/TextStore.java` last to see how objects become lines in the `.txt` file.

| Lecture or tutorial topic | Code example |
| --- | --- |
| Classes, encapsulation, and objects (Labs 3–5) | `Record`, the five role classes, and their services |
| Inheritance, abstraction, and overriding (Labs 6–7) | `Account` and `RoleDashboard` with their role-specific subclasses |
| Swing, AWT, and button events (Lab 8) | `Main`, `LoginPanel`, and each role dashboard |
| Exceptions and text-file I/O (Lab 9) | `SharedDataService` validation and `TextStore` loading/saving |

The short `e -> { ... }` syntax means “run this code when the button is clicked”; it is a shorter way to write the `ActionListener` from the GUI lecture. `() -> { ... }` passes a role action to the shared button helper. `List` and `Map` hold groups of records and form values; `LocalDateTime` compares event deadlines. Password hashing and custom `Graphics2D` painting stay in the shared login and UI classes because account security and the requested rounded Version 2.0 design need them. All role business rules use ordinary methods, loops, and `if` statements.

To run the workflow test:

```sh
javac -d build/classes $(find src/main/java src/test/java -name '*.java')
java -cp build/classes tests.WorkflowTest
java -Djava.awt.headless=true -cp build/classes tests.UiLayoutTest
```

The assignment report still needs your group members' names, IDs, intake code, individual contributions, screenshots from your own run, and GenAI declaration/prompt logs. The assignment labels AI usage as Yellow and requires your group to understand and substantially adapt AI-assisted output before submission.
