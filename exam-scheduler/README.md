# Exam Scheduler

SE 302 project, Section 2, Team 10. A Windows desktop application (Java 17, Swing, no external
libraries) that creates an exam schedule from four input files.

Build and run (JDK 17 and Maven):

```bash
mvn package
java -jar target/exam-scheduler.jar
```

## Classes

The classes follow the design document (`Milestone2/SE302_DesignDocument_2_10_Submission.pdf`).
Every method that still needs work contains `// TODO` and throws `UnsupportedOperationException`.

| Package | Classes | Design section |
|---|---|---|
| `model` | `Student`, `Course`, `Classroom`, `TimeSlot`, `ExamPeriod`, `DataSet`, `Exam`, `RoomAllocation`, `Schedule` | 3.1 |
| `io` | `TextFileReader`, `Line`, `FileParser`, `StudentFileParser`, `CourseFileParser`, `AttendanceFileParser`, `ClassroomFileParser`, `ImportReport`, `ImportMessage`, `Severity`, `ImportFiles`, `ImportOutcome`, `DataImporter` | 3.2 |
| `scheduler` | `ExamScheduler`, `SearchState`, `Placement`, `ConflictGraph`, `FeasibilityChecker`, `RoomAllocator`, `ScheduleValidator`, `PeriodAdvisor`, `SchedulerOptions`, `ScheduleResult`, `Status`, `SearchStoppedException` | 3.3, 4.3, 4.4 |
| `ui` | `Main`, `MainWindow`, `PeriodPanel`, `AppState`, `Phase`, `AppController`, `GenerateWorker`, `ScheduleView`, `ClassroomView`, `StudentView`, `CourseView`, `DayView`, `ImportDialog`, `ImportReportDialog`, `ProgressDialog`, `NoSolutionDialog`, `AboutDialog`, `HelpWindow` | 3.4, 4.5, 4.6, 5 |
| `resources/help` | `index.html`, `getting-started.html`, `file-formats.html`, `generating.html`, `views.html`, `faq.html` | 5.3 |

Unit tests (JUnit 5) go under `src/test/java`.
