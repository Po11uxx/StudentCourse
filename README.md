# Lab 2 – Implicit-Invocation System

## 1. Overview

Lab 2 focuses on evolving an existing **event-driven student registration system** by introducing new functionality **without changing the observable behavior** of the system from the user's perspective. </br> The lab emphasizes:

* Implementing components using the **Observer / EventBus** pattern
* Adding functionality via **new passive components**
* Preserving original system behavior while improving architecture
* All modifications are implemented by subscribing to events and reacting to them

---

## 2. Modifications

The system is refactored with these new components:

* **RegisterStudentHandler**: handles command parsing and registration only
* **Logging** (Modification A): listens to EV_SHOW and logs outputs
* **OverbookedCourseDetector** (Modification B): listens to registration events and detects overbooking
* **CourseConflictDetector** (Modification C): extracted conflict-checking logic


---

## 3. Modification A – Logging Component

### Goal

Add a logging mechanism that records all system output **without changing how output is displayed to the user**.

### Design

* A new `Logging` component is introduced
* It implements `Observer`
* It subscribes to `EventBus.EV_SHOW`
* Every message shown to the user is also written to a log file

### Key Properties

* Passive component
* No changes to existing handlers
* Instantiated in `SystemMain`

### Instantiation

```java
// Modification A
Logging logging = new Logging();
```

---

## 4. Modification B – Overbooked Course Detector

### Goal

Detect and report when a course becomes overbooked after a student registers.

### Design

* New component: `OverbookedCourseDetector`
* Subscribes to a **registration event** announced after a successful registration
* Queries the database to determine if enrollment exceeds course capacity
* Announces a warning message via `EV_SHOW`

### Event Flow

1. User enters `register` command
2. `RegisterStudentHandler` successfully registers the student
3. `EventBus.announce(...)` is called
4. `OverbookedCourseDetector.update()` executes automatically

### Instantiation

```java
// Modification B
OverbookedCourseDetector detector = new OverbookedCourseDetector();
```

---

## 5. Modification C – Course Conflict Detection Extraction

### Goal

Extract course-conflict checking logic from `RegisterStudentHandler` into its own component **without changing observable behavior**.

### Original Behavior

* `RegisterStudentHandler` directly checked for schedule conflicts
* Returned "Registration conflicts" on conflict

### New Design

* Conflict detection moved to `CourseConflictDetector`
* Detector subscribes to registration command events
* Handler queries detector’s result instead of performing conflict logic itself

### Key Constraints

* User-visible behavior must remain unchanged
* Error messages and outputs must be identical

### Initialization
```java
// Modification C
CourseConflictDetector conflictDetector = new CourseConflictDetector(db);
RegisterStudentHandler objCommandEventHandler6 =
        new RegisterStudentHandler(
                db,
                EventBus.EV_REGISTER_STUDENT,
                EventBus.EV_SHOW,
                conflictDetector);
```

## 6. EventBus Usage

The system uses `EventBus.announce(...)` for event publication:

```java
EventBus.announce(eventCode, eventParam);
```


## 9. Conclusion

Lab 2 demonstrates how an event-driven architecture supports incremental system evolution. By introducing new observers and extracting responsibilities into standalone components, the system becomes more modular, extensible, and maintainable—while preserving all original user-visible behavior.
