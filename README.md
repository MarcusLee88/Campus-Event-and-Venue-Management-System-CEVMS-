# Campus Event and Venue Management System (CEVMS)

Java Swing desktop application for the APU OODJ group assignment. The Apache NetBeans project name is **Campus Event and Venue Management System (CEVMS)**. There is no website URL: run the desktop program in NetBeans.

## Run in Apache NetBeans

Open this folder as a Maven project and run `edu.apu.cevms.Main`. Java 17 or newer is required. The project uses only standard Java libraries; Maven is useful for NetBeans project recognition but no downloads are needed. Alternatively, from this folder:

```sh
javac -d build/classes src/main/java/edu/apu/cevms/*.java
java -cp build/classes edu.apu.cevms.Main
```

Run from the project folder so `data/cevms.txt` is found. The file is created and updated automatically. Back it up before replacing or deleting it. The first account you create becomes Event Manager; its password must have at least eight characters. Sign in as that manager to create Organiser, Venue Officer, and Finance Officer accounts. Participants may create their own accounts on the sign-in screen.

## How the roles connect

1. An organiser creates a proposal, submits it, and requests a venue. Category and policy IDs are shown below the organiser's event table.
2. The Event Manager approves or rejects the submitted proposal with remarks. The Venue Officer approves a suitable venue request; overlapping bookings are refused.
3. The organiser opens registration only after both approvals. Participants find events by date, category, and availability, then register within the deadline and capacity limit. The confirmation code appears at registration and in My Registrations.
4. Participants submit a payment reference for paid events. Finance verifies or rejects it. After a qualifying withdrawal, Finance processes the queued refund. Organisers record attendance after the event starts, publish updates, and read feedback from their events.

Dates use `YYYY-MM-DDTHH:MM` in Malaysia local time, for example `2027-01-15T09:00`. Refund eligibility is controlled by the event's capacity/refund policy. A cancellation queues refunds for verified payments. This is a manual payment recording workflow; it does not transfer money.

All persistent records live in the readable UTF-8 [`data/cevms.txt`](data/cevms.txt) file. The program saves it by replacing one snapshot after each successful change. Passwords are stored as salted PBKDF2 hashes. The `TextStore`, `EventService`, abstract `Account` and role subclasses, and Swing `Main` keep file I/O, rules, role behavior, and screens in separate classes. This demonstrates encapsulation, inheritance, abstraction, overriding, and polymorphism in code that follows the class tutorials.

To run the workflow test:

```sh
javac -d build/classes src/main/java/edu/apu/cevms/*.java src/test/java/edu/apu/cevms/*.java
java -cp build/classes edu.apu.cevms.WorkflowTest
```

The assignment report still needs your group members' names, IDs, intake code, individual contributions, screenshots from your own run, and GenAI declaration/prompt logs. The assignment labels AI usage as Yellow and requires your group to understand and substantially adapt AI-assisted output before submission.
