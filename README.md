CS4013 Group 17: UL Student Records System

A Java command-line application that stores student records in CSV files, calculates QCA, generates transcripts and checks progression, based on the UL Handbook of Academic Regulations 2026/27.

GitHub: https://github.com/Sh-2402/CS4013_Student-Record-System

Team
Member	Area	Main classes
Dara	People and login	Person, Student, Faculty, StudentService, StudentRepository, CsvUtil, LoginMenu, InputHelper
Austin	Programmes and registration	Programme, UndergraduateProgramme, PostgraduateProgramme, Module, Registration, ModuleRepository, ProgrammeRepository, RegistrationRepository, ProgrammeService, RegistrationService
Bhumika	Results, QCA and transcripts	Grade, ModuleResult, QcaCalculator, ResultsService, TranscriptService, ResultRepository, StudentMenu, FacultyMenu
Shourjyo	Progression and department	ProgressionRule, UndergraduateProgressionRule, PostgraduateProgressionRule, ProgressionStatus, ProgressionService, DepartmentMenu, Main

Full details of who did what are in the Contributions document in Docs/.

Requirements
Java 21 (Java 17 or newer works)
JUnit 6, already included in lib/ (only needed to run the tests)
How to run the program

Important: always run from the project root folder (the folder that contains Data/, src/ and this README). The program loads its CSV files from Data/, so it cannot find them if it is started from anywhere else.

Option 1: IntelliJ IDEA
File → Open and select the project folder.

If asked, set the Project SDK to Java 21 (File → Project Structure → Project).

In the Project panel, open src/main/Java/Main.java.

Click the green  next to public static void main and choose Run 'Main.main()'.

The program starts in the Run window at the bottom. Type your choices there.

Option 2: VS Code

Install the Extension Pack for Java (Microsoft) if you don't have it.

File → Open Folder and select the project folder.

Open src/main/Java/Main.java.

Click Run just above public static void main.

The program starts in the Terminal panel at the bottom. Type your choices there.

Option 3: Terminal / command prompt

Open a terminal and go to the project folder, for example:

cd C:\Users\<you>\Documents\GitHub\CS4013_Student-Record-System

Compile the program (this creates an out folder):

javac -d out -sourcepath src/main/Java src/main/Java/Main.java

Run it:

java -cp out Main

Using the program
1) At the start screen, enter 1 to log in (or 2 to exit).
2) Enter a user ID from the Test logins table below, for example 101.
3) The menu for that user's role opens. Enter the number of an option.
4) Enter 0 to log out and return to the start screen.

How to run the tests
IntelliJ: right-click src/Test → Run 'All Tests'
VS Code: open the Testing panel (flask icon) → Run Tests

The tests that read or write files use temporary copies, so they never change the data in Data/.

Test logins

There are no passwords. Log in with an ID from Data/users.csv.

Role	User IDs
Student	101–109, 786
Faculty	LEC001–LEC013, F001
Department	D001
Menus

Student

View my transcript
View my semester QCA
View my overall QCA

Faculty

Submit a module result
Look up a student's transcript

Department

Add a student
Add a programme
Add a module
Register a student on a programme
Check a student's progression status
List students who do not progress
Run exam board (for each student who does not progress: repeat the year, withdraw, or no change)
