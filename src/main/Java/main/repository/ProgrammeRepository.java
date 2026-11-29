package main.repository;

import java.util.ArrayList;
import java.util.List;
import main.model.Programme;
import main.model.UndergraduateProgramme;
import main.model.PostgraduateProgramme;

/**
 * Reads and writes programmes in programmes.csv.
 * <p>
 * File format: code,title,department,type
 *
 * @author Austin
 */
public class ProgrammeRepository {

    private final String filePath;

    /**
     * Creates a repository that reads and writes the given CSV file.
     *
     * @param filePath path to programmes.csv
     */
    public ProgrammeRepository(String filePath) {
        this.filePath = filePath;
    }

    /**
     * Reads every programme from the file, skipping the header and any
     * blank or incomplete lines.
     * <p>
     * Creates the appropriate subclass based on the type column:
     * UndergraduateProgramme for UNDERGRAD and PostgraduateProgramme otherwise.
     *
     * @return all programmes in the file
     */
    public List<Programme> loadAll() {
        List<String[]> rows = CsvUtil.readAll(filePath);
        List<Programme> programmes = new ArrayList<>();

        for (int i = 1; i < rows.size(); i++) {
            String[] r = rows.get(i);
            if (r.length < 4) {
                continue;
            }

            Programme p;
            if (r[3].equals("UNDERGRAD")) {
                p = new UndergraduateProgramme(r[0], r[1], r[2]);
            } else {
                p = new PostgraduateProgramme(r[0], r[1], r[2]);
            }
            programmes.add(p);
        }
        return programmes;
    }

    /**
     * Finds a programme by its code.
     *
     * @param code the programme code, e.g. "LM051"
     * @return the programme, or null if no programme has that code
     */
    public Programme findByCode(String code) {
        List<Programme> programmes = loadAll();
        for (Programme p : programmes) {
            if (p.getCode().equals(code)) {
                return p;
            }
        }
        return null; // Return null if no programme with the given code is found
    }

    /**
     * Adds a new programme and rewrites the file with the header and all programmes.
     * <p>
     * Uses getType() to determine the type value written to the CSV file.
     *
     * @param p the programme to add
     */
    public void save(Programme p) {
        List<Programme> programmes = loadAll();
        programmes.add(p);
        List<String[]> rows = new ArrayList<>();
        rows.add(new String[]{"code", "title", "department", "type"}); // header

        for (Programme programme : programmes) {
            rows.add(new String[]{
                    programme.getCode(),
                    programme.getTitle(),
                    programme.getDepartment(),
                    programme.getType()
            });
        }
        CsvUtil.writeAll(filePath, rows);
    }
}