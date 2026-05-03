# Meeting Planner Unit Test Report

## Project Summary
This project implements a meeting planner system in Java with the following core classes:
- `Room`
- `Person`
- `Organization`
- `Meeting`
- `Calendar`
- `Vacation`
- `TimeConflictException`

The implementation includes calendar scheduling, conflict checking, vacation booking, room availability, and agenda printing.

## Test Coverage
JUnit tests were written for:
- `RoomTest` — room creation, validation, and equality
- `PersonTest` — person creation, validation, and equality
- `OrganizationTest` — organization creation, member add/remove, and validation
- `MeetingTest` — meeting creation, validation, conflict detection, and participant handling
- `VacationTest` — vacation creation, validation, and conflict detection
- `CalendarTest` — room registration, meeting scheduling, cancellation, vacation booking, availability lookup, and agenda output

## Test Execution
Run the tests with Maven from the project directory:

```powershell
& "C:\Users\USER\maven\apache-maven-3.9.8\bin\mvn.cmd" -f "meetingplanner\meetingplanner\pom.xml" test
```

Expected result:
- Exit code `0`
- All tests pass

## Verification Results
At the time of writing, tests were executed successfully and the Maven run returned exit code `0`, indicating that the system is working correctly.

