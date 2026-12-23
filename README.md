# Smart Campus Services — Campus Event Management

A console-based Campus Event Management system built in Java demonstrating software design patterns.

## Design Patterns Used
- **MVC** (`controller`, `view`, `model`)
- **Strategy** (`policy.RegistrationPolicy`: `StudentOnlyPolicy`, `StaffOnlyPolicy`, `StaffPriorityPolicy`)
- **Observer** (`observer.EventPublisher`, `EventObserver`, `AuditLogger`, `ParticipantNotifier`, `Dashboard`)
- **State** (`state.EventState`: `DraftState`, `OpenState`, `FullState`, `ClosedState`, `CancelledState`)
- **Command** (`command.Command`, `CommandInvoker`, `CreateEventCommand`, `RegisterCommand`, `CancelRegistrationCommand`, `ChangePolicyCommand`)
- **Facade** (`facade.EventManagementFacade`)
- **Repository** (`repository.Repository<T>`, `EventRepository`, `ParticipantRepository`)
- **Simple Factory** (`policy.PolicyFactory`)

## UML Class Diagram

![Campus Event Management UML](docs/uml.drawio.png)
