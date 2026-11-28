/*
 * Class: CMSC203 Computer Science I
 * Instructor: Prof. Thai
 * Description: Reads sales data from a text file into a ragged 2D array
 *     and writes a summary of the results to a text file.
 * Due: 11/28/2026
 * Platform/compiler: Eclipse, Java (JDK 25)
 * I pledge that I have completed the programming assignment independently.
 * I have not copied the code from a student or any source.
 * I have not given my code to any student.
 * Print your Name here: Akene Crosse
 */

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Scanner;

/**
 * File input/output for the sales data.
 */
public class SalesFileIO {

    /**
     * Reads the file one line at a time. Each line becomes one row, split
     * on spaces, so rows can be different lengths. Blank lines are skipped.
     *
     * @param filename the file to read
     * @return the ragged 2D array of sales
     * @throws FileNotFoundException if the file doesn't exist
     * @throws NumberFormatException if the file has something that isn't a number
     */
    public static double[][] readSalesData(String filename) throws FileNotFoundException {
        // don't know how many rows yet, so collect them in a list first
        ArrayList<double[]> rows = new ArrayList<>();
        Scanner input = new Scanner(new File(filename));

        while (input.hasNextLine()) {
            String line = input.nextLine().trim();
            if (line.isEmpty()) {
                continue;
            }
            String[] tokens = line.split("\\s+");
            double[] row = new double[tokens.length];  // each row its own length
            for (int i = 0; i < tokens.length; i++) {
                row[i] = Double.parseDouble(tokens[i]);
            }
            rows.add(row);
        }
        input.close();

        double[][] data = new double[rows.size()][];
        for (int r = 0; r < rows.size(); r++) {
            data[r] = rows.get(r);
        }
        return data;
    }

    /**
     * Writes the total, average, highest, lowest, every row total and
     * every column total to a file.
     *
     * @param filename the file to write
     * @param data     the sales data
     * @throws IOException if the file can't be written
     */
    public static void writeSummary(String filename, double[][] data) throws IOException {
        PrintWriter out = new PrintWriter(filename);

        out.printf("Total sales: %.2f%n", SalesDataUtility.getTotal(data));
        out.printf("Average sale: %.2f%n", SalesDataUtility.getAverage(data));
        out.printf("Highest sale: %.2f%n", SalesDataUtility.getHighestInArray(data));
        out.printf("Lowest sale: %.2f%n", SalesDataUtility.getLowestInArray(data));
        out.println();

        for (int r = 0; r < data.length; r++) {
            out.printf("Row %d total: %.2f%n", r, SalesDataUtility.getRowTotal(data, r));
        }
        out.println();

        for (int c = 0; c < SalesDataUtility.getMaxColumns(data); c++) {
            out.printf("Column %d total: %.2f%n", c, SalesDataUtility.getColumnTotal(data, c));
        }
        out.println();
        out.println("Programmer: Akene Crosse");

        out.close();
    }
}
