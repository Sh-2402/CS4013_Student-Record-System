package main.ui;

import java.util.Scanner;

/**
 * Provides methods for reading and validating user input.
 * Handles text, integer and menu choice inputs in the
 * student records system.
 */
public class InputHelper {

    private final Scanner scanner = new Scanner(System.in);

    /**
     * Reads a line of text entered by the user.
     *
     * @param prompt the message displayed before reading input
     * @return the text entered by the user
     */
    public String readText(String prompt) {
        System.out.print(prompt);
        return scanner.nextLine();
    }

    /**
     * Reads a whole number entered by the user.
     * Repeatedly prompts the user until a valid integer is entered.
     *
     * @param prompt the message displayed before reading input
     * @return the integer entered by the user
     */
    public int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine();

            try {
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println(
                    "Invalid input. Enter a whole number"
                );
            }
        }
    }

    /**
     * Reads a menu choice within the specified range.
     * Repeatedly prompts the user until a valid choice is entered.
     *
     * @param min the minimum allowed menu choice
     * @param max the maximum allowed menu choice
     * @return a valid menu choice between min and max, inclusive
     */
    public int readChoice(int min, int max) {
        while (true) {
            int choice = readInt("Enter your choice: ");

            if (choice >= min && choice <= max) {
                return choice;
            }

            System.out.println(
                "Invalid choice. Enter a number between "
                + min + " and " + max
            );
        }
    }
}
