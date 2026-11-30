package main.model;

import main.rules.ProgressionRule;

/**
 * Represents a programme of study at UL, such as LM051 Computer Systems.
 * <p>
 * This class is abstract because a programme is always a specific type,
 * such as an undergraduate or postgraduate programme. Each subclass
 * provides its own duration, type and progression rule.
 *
 * @author Austin
 */
public abstract class Programme {

    private final String code;
    private final String title;
    private final String department;

    /**
     * Creates a new programme with its code, title and department.
     *
     * @param code       the unique code of the programme
     * @param title      the title of the programme
     * @param department the department offering the programme
     */
    public Programme(String code, String title, String department) {
        this.code = code;
        this.title = title;
        this.department = department;
    }

    /**
     * Gets the programme code.
     *
     * @return the programme code
     */
    public String getCode() {
        return code;
    }

    /**
     * Gets the programme title.
     *
     * @return the programme title
     */
    public String getTitle() {
        return title;
    }

    /**
     * Gets the department offering the programme.
     *
     * @return the department name
     */
    public String getDepartment() {
        return department;
    }

    /**
     * Returns how many years the programme lasts.
     * Each subclass provides its own duration.
     *
     * @return the programme duration in years
     */
    public abstract int getDurationYears();

    /**
     * Returns the programme type as stored in programmes.csv.
     * Each subclass provides its own type.
     *
     * @return the programme type, e.g. "UNDERGRAD" or "POSTGRAD"
     */
    public abstract String getType();

    /**
     * Returns the progression rule for this type of programme.
     * Each subclass supplies its own rule using the Strategy pattern.
     *
     * @return the progression rule for this programme
     */
    public abstract ProgressionRule getProgressionRule();

    /**
     * Returns a string representation of the programme,
     * including its code, title and department.
     *
     * @return a formatted string containing the programme details
     */
    @Override
    public String toString() {
        return code + " - " + title + " (" + department + ")";
    }

}