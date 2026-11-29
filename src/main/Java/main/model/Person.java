package main.model;

/**
 * Represents a person in the student records system.
 * Stores information shared by Student and Faculty.
 */
public abstract class Person {
    private String name;
    private String id;
    private String email;

    /**
     * Creates a person with a name, ID and email address.
     *
     * @param name the person's name
     * @param id the person's ID
     * @param email the person's email address
     */
    protected Person(String name, String id, String email) {
        this.name = name;
        this.id = id;
        this.email = email;
    }

    /**
     * Gets the person's name.
     *
     * @return the person's name
     */
    public String getName() {
        return name;
    }

    /**
     * Gets the person's ID.
     *
     * @return the person's ID
     */
    public String getId() {
        return id;
    }

    /**
     * Gets the person's email address.
     *
     * @return the person's email address
     */
    public String getEmail() {
        return email;
    }

    /**
     * Gets the role of the person.
     * Each subclass provides its own implementation.
     *
     * @return the person's role
     */
    public abstract String getRole();
}
