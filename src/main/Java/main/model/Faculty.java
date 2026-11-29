package main.model;

import java.util.ArrayList;

/**
 * Represents a faculty member in the student records system.
 * Extends Person and stores the faculty member's department
 * and the modules they teach.
 */
public class Faculty extends Person {

    private ArrayList<Module> modules;
    private String department;

    /**
     * Creates a faculty member with their personal details
     * and department.
     *
     * @param name the faculty member's name
     * @param id the faculty member's ID
     * @param email the faculty member's email address
     * @param department the department the faculty member belongs to
     */
    public Faculty(String name, String id, String email,
                   String department) {
        super(name, id, email);
        modules = new ArrayList<>();
        this.department = department;
    }

    /**
     * Adds a module to the faculty member's list of modules taught.
     * If the module already exists in the list, a message is displayed
     * and it is not added again.
     *
     * @param module the module to add
     */
    public void addModule(Module module) {
        if (modules.contains(module)) {
            System.out.println("Already an existing module");
        } else {
            modules.add(module);
        }
    }

    /**
     * Gets a copy of the modules taught by the faculty member.
     * Returning a new ArrayList to prevent other classes from
     * modifying the original list.
     *
     * @return a copy of the modules taught
     */
    public ArrayList<Module> getModulesTaught() {
        ArrayList<Module> moduleCopy = new ArrayList<>(modules);
        return moduleCopy;
    }

    /**
     * Gets the faculty member's role.
     *
     * @return FACULTY
     */
    @Override
    public String getRole() {
        return "FACULTY";
    }
}
