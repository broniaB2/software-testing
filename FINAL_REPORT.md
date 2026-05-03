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

## How to Push to GitHub
This workspace currently does not contain an initialized Git repository. To push to your GitHub remote, follow these steps:

```powershell
cd "c:\Users\USER\Desktop\2026\year3 semester 2\software testing and verification\Unit Testing Exercise-GROUPC-EVE\meetingplanner\meetingplanner"
git init
git add .
git commit -m "Add meeting planner implementation and unit tests"
git remote add origin https://github.com/broniaB2/software-testing.git
git branch -M main
git push -u origin main
```

If GitHub authentication is required, make sure your Git credentials or SSH key are configured before pushing.

## Notes for the Report
Include these points in your final report:
- What was implemented
- The test plan and classes covered
- How tests were executed
- The successful test result
- That the repo was not yet initialized in this folder and needed Git setup
