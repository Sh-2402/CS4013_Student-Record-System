package main.model;

/**
 * Represents a student's registration on a programme.
 * <p>
 * It links a student to the programme they are enrolled on and tracks
 * their start year, current year of study and registration status.
 * The student ID, programme code and start year cannot be changed after
 * registration is created, while the current year and status can be updated.
 *
 * @author Austin
 */
public class Registration {

    private final String studentId;
    private final String programmeCode;
    private final int startYear;
    private int currentYear;
    private String status;

    /**
     * Creates a new student registration.
     *
     * @param studentId     the unique ID of the student
     * @param programmeCode the code of the programme the student is enrolled on
     * @param startYear     the year the student started the programme
     * @param currentYear   the student's current year of study (must be at least 1)
     * @param status        the registration status (ACTIVE, REPEATING or WITHDRAWN)
     * @throws IllegalArgumentException if the current year is less than 1
     *                                  or the status is invalid
     */
    public Registration(String studentId, String programmeCode, int startYear, int currentYear, String status) {

        if (currentYear < 1) {
            throw new IllegalArgumentException("Current year must be at least 1");
        }

        validateStatus(status);

        this.studentId = studentId;
        this.programmeCode = programmeCode;
        this.startYear = startYear;
        this.currentYear = currentYear;
        this.status = status;
    }

    /**
     * Gets the student's ID.
     *
     * @return the student ID
     */
    public String getStudentId() {
        return studentId;
    }

    /**
     * Gets the code of the programme the student is enrolled on.
     *
     * @return the programme code
     */
    public String getProgrammeCode() {
        return programmeCode;
    }

    /**
     * Gets the year the student started the programme.
     *
     * @return the registration start year
     */
    public int getStartYear() {
        return startYear;
    }

    /**
     * Gets the student's current year of study.
     *
     * @return the current year of study
     */
    public int getCurrentYear() {
        return currentYear;
    }

    /**
     * Gets the student's current registration status.
     *
     * @return the registration status
     */
    public String getStatus() {
        return status;
    }

    /**
     * Returns a string representation of the student's registration,
     * including their student ID, programme code, start year,
     * current year and registration status.
     *
     * @return a formatted string containing the registration details
     */
    @Override
    public String toString() {
        return studentId + " - " + programmeCode + " (" + startYear + " start year, Current Year: " + currentYear
                + ", Status: " + status + ")";
    }

    /**
     * Advances the student's current year of study by one.
     */
    public void advanceYear() {
        currentYear++;
    }

    /**
     * Changes the student's registration status.
     *
     * @param newStatus the new status (ACTIVE, REPEATING or WITHDRAWN)
     * @throws IllegalArgumentException if the supplied status is invalid
     */
    public void changeStatus(String newStatus) {
        validateStatus(newStatus);
        status = newStatus;
    }

    /**
     * Validates that the supplied registration status is one of the
     * three permitted values.
     *
     * @param status the status to validate
     * @throws IllegalArgumentException if the status is not ACTIVE,
     *                                  REPEATING or WITHDRAWN
     */
    private void validateStatus(String status) {
        if (!status.equals("ACTIVE") && !status.equals("REPEATING") && !status.equals("WITHDRAWN")) {
            throw new IllegalArgumentException("Status must be either 'ACTIVE', 'REPEATING', or 'WITHDRAWN'");
        }
    }
}