package main.repository;

import java.util.ArrayList;
import java.util.List;
import main.model.Registration;

/**
 * Reads and writes student registrations in registrations.csv.
 * <p>
 * File format: studentId,programmeCode,startYear,currentYear,status
 *
 * @author Austin
 */
public class RegistrationRepository {

    private static final String[] HEADER =
            {"studentId", "programmeCode", "startYear", "currentYear", "status"};

    private final String filePath;

    /**
     * Creates a repository that reads and writes the given CSV file.
     *
     * @param filePath path to registrations.csv
     */
    public RegistrationRepository(String filePath) {
        this.filePath = filePath;
    }

    /**
     * Reads every registration from the file, skipping the header and any
     * blank or incomplete lines. A line with a bad number or status is
     * skipped with a warning, so one broken line does not stop the program.
     *
     * @return all valid registrations in the file
     */
    public List<Registration> loadAll() {
        List<String[]> rows = CsvUtil.readAll(filePath);
        List<Registration> registrations = new ArrayList<>();

        for (int i = 1; i < rows.size(); i++) { // start at 1 to skip the header
            String[] r = rows.get(i);
            if (r.length < 5) { // skip blank or broken lines
                continue;
            }

            try {
                registrations.add(new Registration(r[0].trim(), r[1].trim(),
                        Integer.parseInt(r[2].trim()), Integer.parseInt(r[3].trim()), r[4].trim()));
            } catch (IllegalArgumentException e) { // bad number or status
                System.err.println("Skipping bad line " + (i + 1) + " in " + filePath);
            }
        }
        return registrations;
    }

    /**
     * Finds a student's registration.
     *
     * @param studentId the student ID
     * @return the registration, or null if the student is not registered
     */
    public Registration findByStudent(String studentId) {
        for (Registration r : loadAll()) {
            if (r.getStudentId().equals(studentId)) {
                return r;
            }
        }
        return null;
    }

    /**
     * Finds every registration on a programme.
     *
     * @param programmeCode the programme code, e.g. "LM051"
     * @return the registrations on that programme (an empty list if none)
     */
    public List<Registration> findByProgramme(String programmeCode) {
        List<Registration> onProgramme = new ArrayList<>();
        for (Registration r : loadAll()) {
            if (r.getProgrammeCode().equals(programmeCode)) {
                onProgramme.add(r);
            }
        }
        return onProgramme;
    }

    /**
     * Adds a new registration to the file.
     *
     * @param r the registration to add
     */
    public void save(Registration r) {
        List<Registration> registrations = loadAll();
        registrations.add(r);
        writeAll(registrations);
    }

    /**
     * Replaces the saved registration for the same student, for example
     * after advanceYear() or changeStatus().
     *
     * @param r the changed registration
     * @throws IllegalArgumentException if the student has no saved registration
     */
    public void update(Registration r) {
        List<Registration> registrations = loadAll();

        for (int i = 0; i < registrations.size(); i++) {
            if (registrations.get(i).getStudentId().equals(r.getStudentId())) {
                registrations.set(i, r);
                writeAll(registrations);
                return;
            }
        }
        throw new IllegalArgumentException("No registration found for student " + r.getStudentId());
    }

    /**
     * Writes the header and all registrations back to the file.
     *
     * @param registrations the registrations to write
     */
    private void writeAll(List<Registration> registrations) {
        List<String[]> rows = new ArrayList<>();
        rows.add(HEADER);

        for (Registration r : registrations) {
            rows.add(new String[] {r.getStudentId(), r.getProgrammeCode(),
                    String.valueOf(r.getStartYear()), String.valueOf(r.getCurrentYear()),
                    r.getStatus()});
        }
        CsvUtil.writeAll(filePath, rows);
    }
}