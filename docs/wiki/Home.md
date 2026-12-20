# Exam Scheduler

Exam Scheduler is a Windows desktop application that creates an exam schedule from four text
files: the students, the courses, the attendance lists and the classrooms. Every exam gets a day,
a time slot and enough classrooms, and the schedule follows these rules:

- a student never has two exams in the same time slot;
- a student never has exams in two consecutive slots of one day;
- a student has at most two exams on one day;
- a classroom holds one exam at a time, and the classrooms of an exam have enough seats for all its
  students (a large course may use several classrooms).

SE 302 Principles of Software Engineering, Section 2, Team 10, İzmir University of Economics.

## Download and install

1. Download `ExamScheduler-1.0.exe` from the
   [Releases page](https://github.com/K1tmir/SE-302-Project/releases).
2. Run it and follow the steps. The installer adds a Start Menu entry and a desktop shortcut.

Java does not need to be installed: the application brings its own Java runtime. The help pages are
inside the application and work offline (press F1).

## Quick start

1. **File > Import Files...** (Ctrl+O): choose the four files and press **Import**. The sample files
   are in the [`sample-data`](https://github.com/K1tmir/SE-302-Project/tree/main/sample-data) folder.
2. On the left, set the **number of days** and the **time slots per day**.
3. Press **Generate Schedule** (F5).
4. Read the schedule in the tabs **By Classroom**, **By Student**, **By Course** and **By Day**
   (Ctrl+1 to Ctrl+4). Click a column header to sort; select rows and press Ctrl+C to copy them.

With the sample data, 10 days with 4 slots give a schedule; 5 days are proved impossible, because
all 20 courses share students.

After editing a file, choose **File > Reload Files** (Ctrl+R) and generate again.

## Input files

| File | One entry | Example |
|---|---|---|
| Students | one student ID per line | `Std_ID_001` |
| Courses | one course code per line | `CourseCode_01` |
| Attendance lists | the course code, then its students on the next line | `CourseCode_01`<br>`['Std_ID_170', 'Std_ID_077']` |
| Classrooms | name and number of seats, separated by a semicolon | `Classroom_01;40` |

A first line that starts with `ALL OF THE` is a title and is skipped. If a file has a mistake,
nothing is imported and the Import Report lists every problem as *file name, line n: text*, for
example `AllAttendanceLists.csv, line 2: C10: Unknown student: Std_ID_999`. The help page
*Input File Formats* lists all checks (C1 to C15).

## When there is no schedule

- **There is no exam schedule for this period**: the program has proved that the rules cannot be
  met, and says why. Add days or slots per day.
- **No schedule was found within 60 seconds**: the search ran out of time; a schedule may still
  exist.

**Find Minimum Days** tries more and more days with the same number of slots per day and offers the
first period that works.

## Building from source

Requirements: JDK 17 and Maven.

```bash
cd exam-scheduler
mvn package                      # compiles and runs the tests
java -jar target/exam-scheduler.jar
```

The tests check the acceptance cases V1 to V4 of the design document with the sample files, and
that the four views show all 800 enrolments of the sample schedule.

The installer is built by the GitHub Actions workflow **Build** (`.github/workflows/build.yml`) on
Windows with `jpackage`; the file `ExamScheduler-1.0.exe` is attached to each run as an artifact.

## Project structure

| Package | Contents |
|---|---|
| `model` | students, courses, classrooms, exam period, exams and the schedule |
| `io` | reading and checking the four input files |
| `scheduler` | feasibility checks, backtracking search, room allocation, validation |
| `ui` | main window, dialogs, the four views and the help window (Swing) |
| `resources/help` | the HTML help pages |

The application uses only the Java standard library.

## Team

Arda Karaman, Arman Şener, Atakan Yılmaz, Burak Can Yılmaz, Dilek Şimal Aydın, Murat Emir Selvi.
