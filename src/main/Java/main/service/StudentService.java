package main.service;

import main.model.Student;
import main.repository.StudentRepository;

/**
 * Provides operations for managing students in the system.
 * Uses StudentRepository to add, find and check student records.
 */
public class StudentService {

    private final StudentRepository studentRepository;

    /**
     * Creates a StudentService using the given student repository.
     *
     * @param studentRepository the repository used to manage student records
     */
    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    /**
     * Adds a new student to the system using the repository.
     *
     * @param s the student to add
     * @throws IllegalArgumentException if the student ID already exists
     */
    public void addStudent(Student s) {
        studentRepository.save(s);
    }

    /**
     * Searches for a student using their student ID.
     *
     * @param id the ID of the student to find
     * @return the matching Student object, or null if not found
     */
    public Student findById(String id) {
        return studentRepository.findById(id);
    }

    /**
     * Checks whether a student ID already exists in the system.
     *
     * @param id the student ID to check
     * @return true if the ID exists, otherwise false
     */
    public boolean idExists(String id) {
        if (studentRepository.findById(id) != null) {
            return true;
        }
        return false;
    }
}
