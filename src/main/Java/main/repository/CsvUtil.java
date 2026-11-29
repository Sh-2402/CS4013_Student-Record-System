package main.repository;

import java.util.List;
import java.util.ArrayList;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.io.BufferedWriter;
import java.io.FileWriter;

/**
 * Provides utility methods for reading and writing CSV files.
 * Splits CSV lines into fields and combines fields into lines.
 * This class is used by repositories to manage CSV data.
 */
public class CsvUtil {

    /**
     * Reads all rows from a CSV file.
     * Each row is split into an array of Strings and added to a List.
     *
     * @param file the path to the CSV file
     * @return a list of String arrays containing the CSV rows
     * @throws IllegalStateException if the file cannot be read
     */
    public static List<String[]> readAll(String file) {
        List<String[]> rows = new ArrayList<>();

        try (BufferedReader reader =
                 new BufferedReader(new FileReader(file))) {

            String line;

            while ((line = reader.readLine()) != null) {
                String[] parts = splitLine(line);
                rows.add(parts);
            }

        } catch (IOException e) {
            System.err.println(
                "Error reading CSV file:" + e.getMessage()
            );
            throw new IllegalStateException(
                "Unable to read CSV file", e
            );
        }

        return rows;
    }

    /**
     * Splits a CSV line into separate fields using commas.
     * Empty fields at the end of the line are preserved.
     *
     * @param line the CSV line to split
     * @return an array containing the separated fields
     */
    public static String[] splitLine(String line) {
        String[] parts = line.split(",", -1);
        return parts;
    }

    /**
     * Combines an array of fields into one comma-separated line.
     *
     * @param fields the fields to combine
     * @return a String containing the fields separated by commas
     */
    public static String joinFields(String[] fields) {
        return String.join(",", fields);
    }

    /**
     * Writes a list of rows to a CSV file.
     * Each row is joined into a comma separated String and
     * written on a new line.
     * Existing file contents are overwritten.
     *
     * @param file the path to the CSV file
     * @param rows the rows to write to the file
     * @throws IllegalStateException if the file cannot be written
     */
    public static void writeAll(String file, List<String[]> rows) {
        try (BufferedWriter writer =
                 new BufferedWriter(new FileWriter(file))) {

            for (String[] row : rows) {
                String parts = joinFields(row);
                writer.write(parts);
                writer.newLine();
            }

        } catch (IOException e) {
            System.err.println(
                "Error writing CSV:" + e.getMessage()
            );
            throw new IllegalStateException(
                "Unable to write CSV file", e
            );
        }
    }
}
