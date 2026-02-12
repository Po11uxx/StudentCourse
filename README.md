# Lab 3: Java RMI Student Registration System

## Overview

This project converts the Lab 2 student registration system into a distributed architecture using Java RMI.

The system is split into three processes:

1. `Database` process:
Hosts the remote database service (`DBInterface`) and owns student/course state.
2. `Server` process:
Looks up the database service, creates remote activity handlers (`IActivity`), and binds them in a separate registry.
3. `Client` process:
Provides the CLI, invokes remote activities, prints results, and logs output on the client side.

## Distributed Architecture

- `DBInterface.java`: Remote DB contract (student/course reads, registration, conflict/overbooking checks).
- `Database.java`: Starts DB registry and binds `DatabaseService`; includes `RegistrationDB` implementation.
- `IActivity.java`: Remote handler contract (`execute()` and `execute(String)`).
- `*Activity.java` classes: Remote command handlers:
  - `ListAllStudentsActivity`
  - `ListAllCoursesActivity`
  - `ListStudentsRegisteredActivity`
  - `ListCoursesRegisteredActivity`
  - `ListCoursesCompletedActivity`
  - `RegisterStudentActivity`
- `Server.java`: Starts activity registry and binds all activity handlers.
- `Client.java`: CLI for users; output and logging happen here.

## Implemented Functional Requirements

- List all students
- List all courses
- List students registered in a course section
- List courses registered by a student
- List courses completed by a student
- Register student for a course with:
  - Course conflict checking
  - Overbooking detection warning
- Client-side logging to `system.log`

## Build and Run

From the project root:

```bash
javac *.java
```

Start services in separate terminals (in this order):

Terminal 1:
```bash
java Database
```

Terminal 2:
```bash
java Server
```

Terminal 3:
```bash
java Client
```

Optional host/port arguments:

- `java Database <dbPort> [studentsFile coursesFile]`
- `java Server [dbHost] [dbPort] [activityPort]`
- `java Client [serverHost] [activityPort]`

Default ports:

- DB registry: `1099`
- Activity registry: `1100`

## Notes

- `Student` and `Course` implement `Serializable` for RMI object transfer.