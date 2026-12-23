# Smart Campus Services — Campus Event Management

A console-based Campus Event Management system built in Java demonstrating software design patterns for **CSE336s: Software Design Patterns (Fall 2026)**.

---

## Team Information

| Name | Student ID |
| --- | --- |
| Lana Mohamed Eltambouly | 2300693 |
| Malak Ashraf Elkayyal | 2300619 |
| Mossad Mohamed ElMahgob | 2300568 |
| Nouran Hesham Eid | 2300556 |

---

## Assigned Scenario

**Scenario B — Smart Campus Services: Campus Event Management**

The application manages campus events, student and staff participants, interchangeable registration policies, automatic waitlisting and priority promotion, event lifecycle states, real-time notifications and audit logging, and reversible user commands with undo history.

### Pre-Loaded Demo Scenario (`Main.seedSampleData`)
On startup, `src/Main.java` automatically seeds sample participants and events covering all three registration policies so the demo can begin immediately:

**Participants**
| ID | Name | Role |
| --- | --- | --- |
| `101` | Lana | `STUDENT` |
| `102` | Malak | `STUDENT` |
| `103` | Mossad | `STUDENT` |
| `201` | Dr. Nouran | `STAFF` |

**Events** *(all start in `DRAFT` state)*
| ID | Title | Date | Capacity | Initial Policy |
| --- | --- | --- | --- | --- |
| `1` | AI Workshop | `2026-11-15` | `2` | `StaffPriorityPolicy` |
| `2` | Student Hackathon | `2026-12-10` | `2` | `StudentOnlyPolicy` |
| `3` | Faculty Seminar | `2026-12-15` | `1` | `StaffOnlyPolicy` |

---

## Java Version

- **Java 17+** *(configured with **JDK 26** in `.idea/misc.xml`)*

---

## Run Instructions

### Option 1: IntelliJ IDEA
1. Open the `Campus-Event-Management` folder in IntelliJ IDEA.
2. Ensure the Project SDK is set to **JDK 17+** / **JDK 26** (`File → Project Structure → Project → SDK`).
3. Open `src/Main.java` and click **Run**.

### Option 2: Command Line (PowerShell / Terminal)
From inside the `Campus-Event-Management` directory:

```bash
javac -d out src/Main.java src/command/*.java src/controller/*.java src/exception/*.java src/facade/*.java src/model/*.java src/observer/*.java src/policy/*.java src/repository/*.java src/state/*.java src/view/*.java
java -cp out Main
```

---

## Design Patterns Used

| Category | Pattern | Key Classes |
| --- | --- | --- |
| Compulsory | **MVC** | `EventController`, `ConsoleView`, `Dashboard`, `model.*` |
| Compulsory | **Strategy** | `RegistrationPolicy`, `StudentOnlyPolicy`, `StaffOnlyPolicy`, `StaffPriorityPolicy` |
| Compulsory | **Observer** | `EventPublisher`, `EventObserver`, `AuditLogger`, `ParticipantNotifier`, `Dashboard` |
| Additional | **State** | `EventState`, `DraftState`, `OpenState`, `FullState`, `ClosedState`, `CancelledState` |
| Additional | **Command** | `Command`, `CommandInvoker`, `CreateEventCommand`, `RegisterCommand`, `CancelRegistrationCommand`, `ChangePolicyCommand` |
| Additional | **Facade** | `EventManagementFacade` |
| Supporting | **Repository** | `Repository<T>`, `EventRepository`, `ParticipantRepository` |
| Supporting | **Simple Factory** | `PolicyFactory` |

---

## Exact Demonstration Sequence

Start the application (`Main.java` automatically seeds the 4 participants and 3 events above), then follow this exact sequence of menu options and inputs:

### Phase 1 — Inspect Seeded Data & Search *(MVC, Facade, Repository)*
1. Choose **`5`** *(List Events)* → verifies Events `#1`, `#2`, and `#3` are loaded in `DRAFT` state.
2. Choose **`11`** *(Show Participants)* → verifies Participants `101`, `102`, `103`, and `201`.
3. Choose **`6`** *(Search Events)* → keyword `AI` → returns Event `#1` (`AI Workshop`).

### Phase 2 — State Guard (`DRAFT`) & Opening Events *(State `DRAFT → OPEN`, Observer)*
4. Choose **`8`** *(Register)* → Participant `101`, Event `2`
   - *Expected:* `ERROR` (`InvalidStateTransitionException`) — cannot register while an event is in `DRAFT`.
5. Choose **`2`** *(Open Event)* → Event `2` *(transitions `Student Hackathon`: `DRAFT → OPEN`; `Dashboard` prints update)*.
6. Choose **`2`** *(Open Event)* → Event `1` *(transitions `AI Workshop`: `DRAFT → OPEN`)*.

### Phase 3 — Eligibility, Duplicates & No-Waitlist Full Event *(Strategy `StudentOnlyPolicy`, State `OPEN → FULL`, Command)*
7. Choose **`8`** *(Register)* → Participant `201` *(STAFF)*, Event `2`
   - *Expected:* `ERROR` (`NotEligibleException`) — staff cannot register under `StudentOnlyPolicy`.
8. Choose **`8`** *(Register)* → Participant `101`, Event `2` → registered (`1/2` seats left).
9. Choose **`8`** *(Register)* → Participant `101`, Event `2`
   - *Expected:* `ERROR` (`DuplicateRegistrationException`) — already registered.
10. Choose **`8`** *(Register)* → Participant `102`, Event `2` → registered (`0/2` seats left); transitions `OPEN → FULL` (`EVENT_FULL`).
11. Choose **`8`** *(Register)* → Participant `103`, Event `2`
    - *Expected:* `ERROR` (`EventFullException`) — `StudentOnlyPolicy` does not allow a waitlist.

### Phase 4 — Runtime Policy Switch *(Strategy, Simple Factory, Command `ChangePolicyCommand`, Observer)*
12. Choose **`10`** *(Change Policy)* → Event `2`, New policy `StaffPriorityPolicy`
    - *Expected:* Swaps Event `#2`'s policy at runtime (`POLICY_CHANGED`).
13. Choose **`8`** *(Register)* → Participant `103`, Event `2`
    - *Expected:* Accepted onto the waitlist (`WAITLISTED`) under the new policy.

### Phase 5 — Waitlist, Staff-Priority Promotion & Auto-Reopen *(Strategy `StaffPriorityPolicy`, State `FULL ↔ OPEN`, Command, Observer)*
14. Choose **`8`** *(Register)* → Participant `101` *(STUDENT)*, Event `1` → registered (`1/2` seats left).
15. Choose **`8`** *(Register)* → Participant `102` *(STUDENT)*, Event `1` → registered (`0/2` seats left; `OPEN → FULL`).
16. Choose **`8`** *(Register)* → Participant `103` *(STUDENT)*, Event `1` → added to waitlist (`WAITLISTED`).
17. Choose **`8`** *(Register)* → Participant `201` *(STAFF)*, Event `1` → added to waitlist (`WAITLISTED`).
18. Choose **`9`** *(Cancel Registration)* → Participant `101`, Event `1`
    - *Expected:* `Dr. Nouran` (`201`, STAFF) is promoted ahead of `Mossad` (`103`, STUDENT) per `StaffPriorityPolicy`; Event `#1` stays `FULL`.
19. Choose **`9`** *(Cancel Registration)* → Participant `102`, Event `1`
    - *Expected:* `Mossad` (`103`, STUDENT) is promoted from the waitlist; Event `#1` stays `FULL`.
20. Choose **`9`** *(Cancel Registration)* → Participant `103`, Event `1`
    - *Expected:* Waitlist is empty, so Event `#1` automatically reopens (`FULL → OPEN`, `REOPENED`).

### Phase 6 — Audit Logs, Notifications, Command History & Undo *(Observer, Command `CommandInvoker`)*
21. Choose **`12`** *(Show Logs)* → Event ID `1` *(or leave blank for all logs)* → displays timestamped `AuditLogger` entries.
22. Choose **`13`** *(Show Notifications)* → Participant `201` → displays `ParticipantNotifier` inbox (`WAITLISTED`, `PROMOTED`).
23. Choose **`14`** *(Show History)* → lists all executed commands recorded by `CommandInvoker`.
24. Choose **`15`** *(Undo)* → undoes the last `CancelRegistrationCommand` (re-registers `103` in Event `#1`, transitioning `OPEN → FULL`).

### Phase 7 — Staff-Only Policy & Terminal States (`CLOSED` / `CANCELLED`) *(Strategy `StaffOnlyPolicy`, State)*
25. Choose **`2`** *(Open Event)* → Event `3` (`Faculty Seminar`: `DRAFT → OPEN`).
26. Choose **`8`** *(Register)* → Participant `101` *(STUDENT)*, Event `3`
    - *Expected:* `ERROR` (`NotEligibleException`) — students cannot register under `StaffOnlyPolicy`.
27. Choose **`8`** *(Register)* → Participant `201` *(STAFF)*, Event `3` → registered (`0/1` seats left; `OPEN → FULL`).
28. Choose **`3`** *(Close Event)* → Event `1` → transitions Event `#1` to terminal `CLOSED` state.
29. Choose **`8`** *(Register)* → Participant `101`, Event `1`
    - *Expected:* `ERROR` (`InvalidStateTransitionException`) — closed events block registrations.
30. Choose **`4`** *(Cancel Event)* → Event `3` → transitions Event `#3` to terminal `CANCELLED` state.
31. Choose **`0`** *(Exit)* to terminate the application.

---

## UML Class Diagram

![Campus Event Management UML](docs/uml.drawio.png)
