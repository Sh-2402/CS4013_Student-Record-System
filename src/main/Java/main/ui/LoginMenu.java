package main.ui;

import java.util.List;
import main.repository.CsvUtil;

/**
 * Handles user login for the student records system.
 * Reads user IDs and roles from users.csv and identifies
 * if a user is a student, faculty member or department user.
 */
public class LoginMenu {

    private static final String USERS_FILE = "Data/users.csv";

    private final InputHelper input;

    /**
     * Creates a login menu with a new InputHelper object.
     */
    public LoginMenu() {
        this(new InputHelper());
    }

    /**
     * Creates the login menu using a shared input helper.
     *
     * @param input the shared input helper created by Main
     */
    public LoginMenu(InputHelper input) {
        this.input = input;
    }

    /**
     * Asks the user to enter their ID and searches for
     * a matching record in users.csv.
     *
     * @return a String array containing the user ID and role,
     *         or null if the ID is not found
     */
    public String[] login() {
        String id = input.readText("Enter your user ID: ").trim();
        List<String[]> users = CsvUtil.readAll(USERS_FILE);

        for (int i = 1; i < users.size(); i++) {
            String[] user = users.get(i);

            if (user.length == 2 && id.equals(user[0].trim())) {
                return new String[] {
                    user[0].trim(), user[1].trim()
                };
            }
        }

        System.out.println("User ID not found");
        return null;
    }

    /**
     * Starts the login process.
     * If a valid user is found, the user's role is passed
     * to openMenuForRole().
     */
    public void start() {
        String[] user = login();

        if (user != null) {
            openMenuForRole(user[1]);
        }
    }

    /**
     * Displays a message based on the user's role.
     * Supports STUDENT, FACULTY and DEPARTMENT roles.
     * Displays an error message if the role is not recognised.
     *
     * @param role the role of the logged-in user
     */
    public void openMenuForRole(String role) {
        if ("STUDENT".equals(role)) {
            System.out.println("Opening Student Menu");
        } else if ("FACULTY".equals(role)) {
            System.out.println("Opening Faculty Menu");
        } else if ("DEPARTMENT".equals(role)) {
            System.out.println("Opening Department Menu");
        } else {
            System.out.println("Invalid role");
        }
    }
}
