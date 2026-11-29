package main.repository;

import java.util.ArrayList;
import java.util.List;
import main.model.Module;

/**
 * Reads and writes modules in modules.csv.
 * <p>
 * File format: code,title,credits,semester,lecturerId
 *
 * @author Austin
 */
public class ModuleRepository {

    private final String filePath;

    /**
     * Creates a repository that reads and writes the given CSV file.
     *
     * @param filePath path to modules.csv
     */
    public ModuleRepository(String filePath) {
        this.filePath = filePath;
    }

    /**
     * Reads every module from the file, skipping the header and any
     * blank or incomplete lines.
     *
     * @return all modules in the file
     */
    public List<Module> loadAll() {
        List<String[]> rows = CsvUtil.readAll(filePath);
        List<Module> modules = new ArrayList<>();

        for (int i = 1; i < rows.size(); i++) { // start at 1 to skip the header
            String[] r = rows.get(i);
            if (r.length < 5) { // skip blank or broken lines
                continue;
            }
            Module m = new Module(r[0], r[1], Integer.parseInt(r[2]), Integer.parseInt(r[3]), r[4]);
            modules.add(m);
        }
        return modules;
    }

    /**
     * Finds a module by its code.
     *
     * @param code the module code, e.g. "CS4013"
     * @return the module, or null if no module has that code
     */
    public Module findByCode(String code) {
        List<Module> modules = loadAll();
        for (Module m : modules) {
            if (m.getCode().equals(code)) {
                return m;
            }
        }
        return null; // Return null if no module with the given code is found
    }

    /**
     * Adds a new module and rewrites the file with the header and all modules.
     *
     * @param m the module to add
     */
    public void save(Module m) {
        List<Module> modules = loadAll();
        modules.add(m);
        List<String[]> rows = new ArrayList<>();
        rows.add(new String[]{"code", "title", "credits", "semester", "lecturerId"}); // header

        for (Module module : modules) {
            rows.add(new String[]{
                    module.getCode(),
                    module.getTitle(),
                    String.valueOf(module.getCredits()),
                    String.valueOf(module.getSemester()),
                    module.getLecturerId()
            });
        }
        CsvUtil.writeAll(filePath, rows);
    }
}