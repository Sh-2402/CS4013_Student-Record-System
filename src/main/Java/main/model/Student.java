package main.model;

import java.util.ArrayList;

/**
 * Represents a student in the student records system.
 * Extends Person and stores the student's registration
 * and module results.
 */
public class Student extends Person {

    private Registration registration;
    private ArrayList<ModuleResult> results = new ArrayList<>();

    /**
     * Creates a student with their personal details and registration.
     *
     * @param name the student's name
     * @param id the student's ID
     * @param email the student's email address
     * @param registration the student's programme registration
     */
    public Student(String name, String id, String email,
                   Registration registration) {
        super(name, id, email);
        this.registration = registration;
    }

    /**
     * Gets the student's programme registration.
     *
     * @return the student's registration, or null if not assigned
     */
    public Registration getRegistration() {
        return registration;
    }

    /**
     * Gets the student's role.
     *
     * @return STUDENT
     */
    @Override
    public String getRole() {
        return "STUDENT";
    }

    /**
     * Gets a copy of the student's module results.
     * Returning a new ArrayList to prevent other classes from
     * modifying the original results list.
     *
     * @return a copy of the student's module results
     */
    public ArrayList<ModuleResult> getResults() {
        return new ArrayList<>(results);
    }
}

