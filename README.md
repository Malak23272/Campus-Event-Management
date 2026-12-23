# Smart Campus Services — Campus Event Management

A console-based Campus Event Management system built in Java demonstrating software design patterns for **CSE336s: Software Design Patterns (Fall 2026)**.

## Team Information
- **Team ID:** `<Insert Team ID>`
- **Members:**
  | Name | Student ID |
  | --- | --- |
  | Lana Mohamed Eltambouly | 2300693 |
  | Malak Ashraf Elkayyal | 2300619 |
  | Mossad Mohamed ElMahgob | 2300568 |
  | Nouran Hesham Eid | 2300556 |

## Assigned Scenario
**Scenario B — Smart Campus Services: Campus Event Management**

The application manages campus events, student and staff participants, dynamic registration policies, automatic waitlisting and priority promotion, event lifecycle states, real-time notifications/audit logging, and reversible user commands with undo history.

## Java Version
- **Java 26 (JDK 26)** *(configured in `.idea/misc.xml`)*
- `src/Main.java` uses the Java 25+ compact source file (`void main()`) entry point, so **JDK 25 or JDK 26** is required to compile and run.

## Run Instructions

### Option 1: IntelliJ IDEA
1. Open the `Campus-Event-Management` folder in IntelliJ IDEA.
2. Ensure the Project SDK is set to **JDK 26** (`File → Project Structure → Project → SDK`).
3. Open `src/Main.java` and click **Run**.

### Option 2: Command Line (PowerShell / Terminal)
From inside the `Campus-Event-Management` directory:

```bash
javac -d out src/Main.java src/command/*.java src/controller/*.java src/exception/*.java src/facade/*.java src/model/*.java src/observer/*.java src/policy/*.java src/repository/*.java src/state/*.java src/view/*.java
java -cp out Main
```

## Design Patterns Used
- **MVC** (`controller`, `view`, `model`)
- **Strategy** (`policy.RegistrationPolicy`: `StudentOnlyPolicy`, `StaffOnlyPolicy`, `StaffPriorityPolicy`)
- **Observer** (`observer.EventPublisher`, `EventObserver`, `AuditLogger`, `ParticipantNotifier`, `Dashboard`)
- **State** (`state.EventState`: `DraftState`, `OpenState`, `FullState`, `ClosedState`, `CancelledState`)
- **Command** (`command.Command`, `CommandInvoker`, `CreateEventCommand`, `RegisterCommand`, `CancelRegistrationCommand`, `ChangePolicyCommand`)
- **Facade** (`facade.EventManagementFacade`)
- **Repository** (`repository.Repository<T>`, `EventRepository`, `ParticipantRepository`)
- **Simple Factory** (`policy.PolicyFactory`)

## Exact Demonstration Sequence

Run the application and enter the following sequence of menu choices and inputs to demonstrate every feature and design pattern end-to-end:

### 1. Setup Event & Participants *(MVC, Facade, Repository, Simple Factory, Command, State `DRAFT`, Observer)*
1. Choose **`1`** *(Create Event)*:
   - Event title: `AI Workshop`
   - Event date (YYYY-MM-DD): `2026-11-15`
   - Capacity: `2`
   - Policy type: `StudentOnlyPolicy`
   - *Result:* Creates Event `#1` in `DRAFT` state; `Dashboard` and `AuditLogger` receive `STATUS_CHANGED`.
2. Choose **`7`** *(Add Participant)* four times:
   - `101` | `Lana` | `STUDENT`
   - `102` | `Malak` | `STUDENT`
   - `103` | `Mossad` | `STUDENT`
   - `201` | `Dr. Nouran` | `STAFF`
3. Choose **`5`** *(List Events)* and **`11`** *(Show Participants)* to verify stored entities.

### 2. State Guard (`DRAFT`) & Opening the Event *(State `DRAFT → OPEN`, Observer)*
4. Choose **`8`** *(Register)* → Participant ID `101`, Event ID `1`:
   - *Result:* Blocked with `ERROR` (`InvalidStateTransitionException`) because Event `#1` is still in `DRAFT`.
5. Choose **`2`** *(Open Event)* → Event ID `1`:
   - *Result:* Transitions `DRAFT → OPEN`; `Dashboard` prints the live status update.

### 3. Eligibility Check, Duplicate Guard & Filling the Event *(Strategy `StudentOnlyPolicy`, State `OPEN → FULL`, Command)*
6. Choose **`8`** *(Register)* → Participant ID `201` *(STAFF)*, Event ID `1`:
   - *Result:* Rejected with `NotEligibleException` under `StudentOnlyPolicy`.
7. Choose **`8`** *(Register)* → Participant ID `101`, Event ID `1`:
   - *Result:* Registered (`1/2` seats left).
8. Choose **`8`** *(Register)* → Participant ID `101`, Event ID `1`:
   - *Result:* Rejected with `DuplicateRegistrationException`.
9. Choose **`8`** *(Register)* → Participant ID `102`, Event ID `1`:
   - *Result:* Registered (`0/2` seats left); event automatically transitions `OPEN → FULL` and publishes `EVENT_FULL`.

### 4. Waitlist Blocking & Runtime Policy Switch *(Strategy, Simple Factory, Command `ChangePolicyCommand`)*
10. Choose **`8`** *(Register)* → Participant ID `103`, Event ID `1`:
    - *Result:* Rejected with `EventFullException` because `StudentOnlyPolicy` does not allow a waitlist.
11. Choose **`10`** *(Change Policy)* → Event ID `1`, New policy type `StaffPriorityPolicy`:
    - *Result:* Dynamically swaps the event's registration policy at runtime (`POLICY_CHANGED`).

### 5. Waitlist, Priority Promotion & Auto-Reopen *(Strategy `StaffPriorityPolicy`, State `FULL ↔ OPEN`, Command, Observer)*
12. Choose **`8`** *(Register)* → Participant ID `103` *(STUDENT)*, Event ID `1`:
    - *Result:* Added to waitlist (`WAITLISTED`).
13. Choose **`8`** *(Register)* → Participant ID `201` *(STAFF)*, Event ID `1`:
    - *Result:* Added to waitlist (`WAITLISTED`).
14. Choose **`9`** *(Cancel Registration)* → Participant ID `101`, Event ID `1`:
    - *Result:* `Dr. Nouran` (`201`, STAFF) is promoted ahead of `Mossad` (`103`, STUDENT) per `StaffPriorityPolicy`; event remains `FULL`.
15. Choose **`9`** *(Cancel Registration)* → Participant ID `102`, Event ID `1`:
    - *Result:* `Mossad` (`103`, STUDENT) is promoted from the waitlist; event remains `FULL`.
16. Choose **`9`** *(Cancel Registration)* → Participant ID `103`, Event ID `1`:
    - *Result:* Waitlist is now empty, so the event automatically reopens (`FULL → OPEN`, publishes `REOPENED`).

### 6. Search, Logs, Notifications, History & Undo *(Repository, Observer, Command `CommandInvoker`)*
17. Choose **`6`** *(Search Events)* → Search keyword `AI`:
    - *Result:* Displays Event `#1` (`OPEN`, `Staff Priority Policy`, `1/2` seats left).
18. Choose **`12`** *(Show Logs)* → Event ID `1` *(or leave blank for all logs)*:
    - *Result:* Displays timestamped `AuditLogger` entries for every state, policy, and registration change.
19. Choose **`13`** *(Show Notifications)* → Participant ID `201`:
    - *Result:* Displays `ParticipantNotifier` inbox messages (`WAITLISTED` and `PROMOTED`).
20. Choose **`14`** *(Show History)*:
    - *Result:* Lists all successfully executed commands stored in `CommandInvoker`.
21. Choose **`15`** *(Undo)*:
    - *Result:* Undoes the last `CancelRegistrationCommand` (re-registers `103` into Event `#1`, returning it to `FULL`).

### 7. Terminal State (`CLOSED`) & Exit *(State)*
22. Choose **`3`** *(Close Event)* → Event ID `1`:
    - *Result:* Transitions event to terminal `CLOSED` state.
23. Choose **`8`** *(Register)* → Participant ID `101`, Event ID `1`:
    - *Result:* Rejected with `InvalidStateTransitionException` (closed events block registrations).
24. Choose **`0`** *(Exit)* to terminate the application.

## UML Class Diagram

![Campus Event Management UML](docs/uml.drawio.png)
