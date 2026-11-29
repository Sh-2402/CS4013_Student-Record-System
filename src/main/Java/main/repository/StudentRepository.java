package main.repository;

import main.model.Student;
import java.util.ArrayList;
import java.util.List;

/**
 * Manages student records stored in a CSV file.
 * Loads students into an ArrayList and provides methods
 * for saving and searching student records.
 */
public class StudentRepository {

    private ArrayList<Student> students = new ArrayList<>();
    private final String filePath;

    /**
     * Creates a student repository using the default
     * Data/students.csv file.
     */
    public StudentRepository() {
        this("Data/students.csv");
    }

    /**
     * Creates a student repository using the specified CSV file.
     * Student records are loaded when the repository is created.
     *
     * @param filePath the path to the student CSV file
     */
    public StudentRepository(String filePath) {
        this.filePath = filePath;
        loadStudents();
    }

    /**
     * Reads student records from the CSV file and adds valid
     * records to the students ArrayList.
     * Skips the header and records with missing or empty fields.
     */
    private void loadStudents() {
        List<String[]> rows = CsvUtil.readAll(filePath);

        for (int i = 1; i < rows.size(); i++) {
            String[] parts = rows.get(i);

            if (parts.length == 3) {
                boolean valid = true;

                for (int j = 0; j < parts.length; j++) {
                    if (parts[j].trim().isEmpty()) {
                        valid = false;
                    }
                }

                if (valid) {
                    Student studentObj = new Student(
                        parts[1], parts[0], parts[2], null
                    );
                    students.add(studentObj);
                } else {
                    System.out.println(
                        "Invalid CSV record: One or more fields are empty - "
                        + CsvUtil.joinFields(parts)
                    );
                }

            } else {
                System.out.println(
                    "Invalid CSV record: Incorrect number of fields - "
                    + CsvUtil.joinFields(parts)
                );
            }
        }
    }

    /**
     * Returns a copy of all students currently loaded
     * in the repository.
     * The copy prevents other classes from 
     * modifying the original students ArrayList.
     *
     * @return a copy of the student records
     */
    public ArrayList<Student> loadAll() {
        return new ArrayList<>(students);
    }

    /**
     * Saves a new student to the CSV file and adds the
     * student to the ArrayList.
     * Prevents students with duplicate IDs from being added.
     *
     * @param s the student to save
     * @throws IllegalArgumentException if the student ID already exists
     */
    public void save(Student s) {
        if (findById(s.getId()) != null) {
            throw new IllegalArgumentException(
                "Student ID already exists"
            );
        }

        List<String[]> rows = CsvUtil.readAll(filePath);

        String[] newRow = {
            s.getId(), s.getName(), s.getEmail()
        };

        rows.add(newRow);

        CsvUtil.writeAll(filePath, rows);
        students.add(s);
    }

    /**
     * Searches for a student using their student ID.
     *
     * @param id the ID of the student to find
     * @return the matching Student object, or null if not found
     */
    public Student findById(String id) {
        for (Student s : students) {
            if (s.getId().equals(id)) {
                return s;
            }
        }
        return null;
    }
}
