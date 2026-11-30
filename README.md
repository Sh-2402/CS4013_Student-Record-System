# CS4013 Group 17: UL Student Records System

A Java command-line application that stores student records in CSV files, calculates QCA,
generates transcripts and checks progression, based on the UL Handbook of Academic
Regulations 2026/27.

GitHub: https://github.com/Sh-2402/CS4013_Student-Record-System

## Team

| Member   | Area                          | Main classes |
|----------|-------------------------------|--------------|
| Dara     | People and login              | Person, Student, Faculty, StudentService, StudentRepository, CsvUtil, LoginMenu, InputHelper |
| Austin   | Programmes and registration   | Programme, UndergraduateProgramme, PostgraduateProgramme, Module, Registration, ModuleRepository, ProgrammeRepository, RegistrationRepository, ProgrammeService, RegistrationService |
| Bhumika  | Results, QCA and transcripts  | Grade, ModuleResult, QcaCalculator, ResultsService, TranscriptService, ResultRepository, StudentMenu, FacultyMenu |
| Shourjyo | Progression and department    | ProgressionRule, UndergraduateProgressionRule, PostgraduateProgressionRule, ProgressionStatus, ProgressionService, DepartmentMenu, Main |

Full details of who did what are in the Contributions document in `Docs/`.

## Requirements

- Java 21 (Java 17 or newer works)
- JUnit 6, already included in `lib/` (only needed to run the tests)

## How to run the program

**Important:** always run from the project root folder (the folder that contains `Data/`,
`src/` and this README). The program loads its CSV files from `Data/`, so it cannot find
them if it is started from anywhere else.

### Option 1: IntelliJ IDEA
1. **File → Open** and select the project folder.
2. If asked, set the Project SDK to Java 21 (**File → Project Structure → Project**).
3. In the Project panel, open `src/main/Java/Main.java`.
4. Click the green ▶ next to `public static void main` and choose **Run 'Main.main()'**.
5. The program starts in the **Run** window at the bottom. Type your choices there.

### Option 2: VS Code
1. Install the **Extension Pack for Java** (Microsoft) if you don't have it.
2. **File → Open Folder** and select the project folder.
3. Open `src/main/Java/Main.java`.
4. Click **Run** just above `public static void main`.
5. The program starts in the **Terminal** panel at the bottom. Type your choices there.

### Option 3: Terminal / command prompt
1. Open a terminal and go to the project folder, for example:
   ```
   cd C:\Users\<you>\Documents\GitHub\CS4013_Student-Record-System
   ```
2. Compile the program (this creates an `out` folder):
   ```
   javac -d out -sourcepath src/main/Java src/main/Java/Main.java
   ```
3. Run it:
   ```
   java -cp out Main
   ```

### Using the program
1. At the start screen, enter **1** to log in (or **2** to exit).
2. Enter a user ID from the **Test logins** table below, for example `101`.
3. The menu for that user's role opens. Enter the number of an option.
4. Enter **0** to log out and return to the start screen.


## How to run the tests

- **IntelliJ:** right-click `src/Test` → **Run 'All Tests'**
- **VS Code:** open the **Testing** panel (flask icon) → **Run Tests**

The tests that read or write files use temporary copies, so they never change the data in `Data/`.

## Test logins

There are no passwords. Log in with an ID from `Data/users.csv`.

| Role       | User IDs |
|------------|----------|
| Student    | 101–109, 786 |
| Faculty    | LEC001–LEC013, F001 |
| Department | D001 |

## Menus

**Student**
1. View my transcript
2. View my semester QCA
3. View my overall QCA

**Faculty**
1. Submit a module result
2. Look up a student's transcript

**Department**
1. Add a student
2. Add a programme
3. Add a module
4. Register a student on a programme
5. Check a student's progression status
6. List students who do not progress
7. Run exam board (for each student who does not progress: repeat the year, withdraw, or no change)
