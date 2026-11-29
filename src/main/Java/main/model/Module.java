package main.model;

/**
 * Represents a module (subject) taught at UL, such as CS4013 Object Oriented Development.
 * <p>
 * A module has a fixed code, title, number of credits, semester and lecturer.
 * Once created, a module cannot be changed.
 *
 * @author Austin
 */
public class Module {

    private final String code;
    private final String title;
    private final int credits;
    private final int semester;
    private final String lecturerId;

    /**
     * Creates a new module.
     *
     * @param code       the module code, e.g. "CS4013"
     * @param title      the module title, e.g. "Object Oriented Development"
     * @param credits    the number of credits the module is worth; must be positive
     * @param semester   the semester the module runs in; must be 1 or 2
     * @param lecturerId the ID of the lecturer who teaches the module
     * @throws IllegalArgumentException if credits are not positive or the semester is not 1 or 2
     */
    public Module(String code, String title, int credits, int semester, String lecturerId) {

        if (credits <= 0) {
            throw new IllegalArgumentException("Credits must be positive");
        }

        if (semester != 1 && semester != 2) {
            throw new IllegalArgumentException("Semester must be either 1 or 2");
        }

        this.code = code;
        this.title = title;
        this.credits = credits;
        this.semester = semester;
        this.lecturerId = lecturerId;
    }

    /**
     * Returns the module code.
     *
     * @return the module code, e.g. "CS4013"
     */
    public String getCode() {
        return code;
    }

    /**
     * Returns the module title.
     *
     * @return the module title
     */
    public String getTitle() {
        return title;
    }

    /**
     * Returns the number of credits the module is worth.
     * Credits are used to weight grades when calculating QCA.
     *
     * @return the number of credits
     */
    public int getCredits() {
        return credits;
    }

    /**
     * Returns the semester the module runs in.
     *
     * @return 1 for autumn or 2 for spring
     */
    public int getSemester() {
        return semester;
    }

    /**
     * Returns the ID of the lecturer who teaches the module.
     *
     * @return the lecturer's ID
     */
    public String getLecturerId() {
        return lecturerId;
    }

    /**
     * Returns a readable summary of the module,
     * e.g. "CS4013 - Object Oriented Development (6 credits, Sem 1)".
     *
     * @return a one-line description of the module
     */
    @Override
    public String toString() {
        return code + " - " + title + " (" + credits + " credits, Sem " + semester + ")";
    }
}