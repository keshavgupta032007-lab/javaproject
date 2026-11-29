# Campus Placement Interview Scheduler

Project Code: JAVA-P078

## About the project

This is a simple console-based Java application for managing college placement interviews. It helps the placement team register companies, students, job roles and interview panels, create interview slots and schedule interviews for eligible students without overlapping schedules.

The project uses Core Java only. All records are stored in memory using Java collections, so no database or external library is needed.

## Features

- Add, view and search companies, job roles and interview panels.
- Register students and their placement applications.
- Check student eligibility using minimum CGPA.
- Create future interview slots and view available slots.
- Prevent overlapping interviews for the same student or panel.
- Complete, cancel and reschedule interviews while keeping the old rescheduled record.
- View recruiter-wise schedules, pending interviews and selection summaries.
- Handle invalid input, duplicate IDs and invalid interview timings.

## Java concepts used

| Concept | Use in the project |
| --- | --- |
| OOP | Classes, objects, constructors and encapsulation |
| ArrayList | Store records and interview lists |
| HashMap | Look up students, roles, applications and slots by ID |
| Comparator | Sort slots and interview reports |
| Stream API | Filter eligible applications and pending interviews |
| Scanner | Read console input |
| Exception handling | Handle invalid input and scheduling errors |
| LocalDate and LocalDateTime | Store dates and interview timings |

## Project structure

```text
CampusPlacementHumanized/
├── Main.java
├── Company.java
├── Student.java
├── JobRole.java
├── InterviewPanel.java
├── InterviewSlot.java
├── Interview.java
├── PlacementApplication.java
├── CompanyDAO.java
├── ApplicationDAO.java
├── InterviewDAO.java
├── PlacementService.java
├── ScheduleService.java
├── ReportService.java
└── README.md
```

`Main.java` handles the menu and user input. The model classes store record details, the DAO classes manage in-memory data, and the service classes handle validation, scheduling and reports.

## Requirements

- JDK 8 or later.
- A terminal or an editor such as VS Code.
- No MySQL, JDBC, Maven or Spring Boot required.

## How to run

1. Extract the ZIP file.
2. Open the `CampusPlacementHumanized` folder in VS Code or a terminal.
3. Check the Java installation:

   ```bash
   java -version
   javac -version
   ```

4. Compile all Java files:

   ```bash
   javac *.java
   ```

5. Run the program:

   ```bash
   java Main
   ```

## Console menu

```text
===== CAMPUS PLACEMENT INTERVIEW SCHEDULER =====
1. Register company / job role / interview panel
2. Add student and placement application
3. Add or view interview slots
4. Allocate an interview
5. Update interview status / reschedule
6. Recruiter-wise schedules
7. Pending interviews
8. Candidate selection summary
9. Exit
```

## Sample test

Enter the following records in the same program session. Use a date that is in the future when you run the application; replace the example date if necessary.

| Record | Menu / submenu | Example input (in prompt order) |
| --- | --- | --- |
| Company | 1 / 1 | 1, Infosys |
| Job role | 1 / 2 | 101, 1, Java Developer, 7.0 |
| Panel | 1 / 3 | 201, 1, Panel A |
| Student | 2 / 1 | 1001, Rahul, 8.5 |
| Application | 2 / 2 | 301, 1001, 101, 2027-01-15, 10:00-12:00 |
| Slot | 3 / 1 | 401, 101, 201, 2027-01-15 10:00, 2027-01-15 10:30 |
| Allocate | 4 | 301, 401 |

Enter each value separately when prompted. Dates use `yyyy-MM-dd` and interview timings use `yyyy-MM-dd HH:mm`. CGPA must be between 0 and 10.

Expected allocation message:

```text
Interview scheduled successfully.
```

Try allocating the same application to the same slot again. Expected message:

```text
Allocation rejected: Interview time conflict.
```

Choose option 7 to view pending interviews. Choose option 5, then 1, enter interview ID 1 and choose result 1 (Selected). Finally, choose option 8 to see the selection summary:

```text
Infosys | Selected: 1 | Not Selected: 0
```

Choose option 9 to exit.

## Limitations

- Records are lost when the program closes because this version uses in-memory collections rather than a database.
- CGPA is the only eligibility criterion.
- Preferred dates and time windows are recorded but are not mandatory scheduling restrictions.
- The application has a console interface only.
