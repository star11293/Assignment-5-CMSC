/*
 * Class: CMSC203 Computer Science I
 * Instructor: Prof. Thai
 * Description: Console driver. Asks for the input and output file names,
 *     shows the sales statistics and writes the summary file.
 * Due: 11/28/2026
 * Platform/compiler: Eclipse, Java (JDK 25)
 * I pledge that I have completed the programming assignment independently.
 * I have not copied the code from a student or any source.
 * I have not given my code to any student.
 * Print your Name here: Akene Crosse
 */

import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Scanner;

/**
 * Console version of the Store Sales Data Processor.
 */
public class SalesAppDriver {

    /**
     * Reads the data, prints the results and writes the summary.
     *
     * @param args not used
     */
    public static void main(String[] args) {
        Scanner keyboard = new Scanner(System.in);
        System.out.println("=== Store Sales Data Processor ===");

        // keep asking until a file loads
        double[][] data = null;
        while (data == null) {
            System.out.print("Enter input file name: ");
            String inFile = keyboard.nextLine().trim();
            try {
                data = SalesFileIO.readSalesData(inFile);
            } catch (FileNotFoundException e) {
                System.out.println("ERROR: " + inFile + " was not found. Try again.");
            } catch (NumberFormatException e) {
                System.out.println("ERROR: " + inFile + " has a value that isn't a number. Try again.");
            }
        }

        printResults(data);

        // keep asking until the summary is written
        boolean saved = false;
        while (!saved) {
            System.out.print("\nEnter output file name: ");
            String outFile = keyboard.nextLine().trim();
            try {
                SalesFileIO.writeSummary(outFile, data);
                System.out.println("Summary written to " + outFile);
                saved = true;
            } catch (IOException e) {
                System.out.println("ERROR: could not write " + outFile + ". Try again.");
            }
        }

        System.out.println("\nProgrammer: Akene Crosse");
        keyboard.close();
    }

    /**
     * Prints the overall stats, each department and each day.
     *
     * @param data the sales data
     */
    public static void printResults(double[][] data) {
        System.out.println();
        System.out.printf("Total sales: %.2f%n", SalesDataUtility.getTotal(data));
        System.out.printf("Average sale: %.2f%n", SalesDataUtility.getAverage(data));
        System.out.printf("Highest sale: %.2f%n", SalesDataUtility.getHighestInArray(data));
        System.out.printf("Lowest sale: %.2f%n", SalesDataUtility.getLowestInArray(data));

        System.out.println();
        for (int r = 0; r < data.length; r++) {
            System.out.printf("Department %d: total %.2f, highest %.2f, lowest %.2f (%d days)%n",
                    r, SalesDataUtility.getRowTotal(data, r),
                    SalesDataUtility.getHighestInRow(data, r),
                    SalesDataUtility.getLowestInRow(data, r),
                    data[r].length);
        }

        System.out.println();
        for (int c = 0; c < SalesDataUtility.getMaxColumns(data); c++) {
            System.out.printf("Day %d total: %.2f%n", c, SalesDataUtility.getColumnTotal(data, c));
        }
    }
}
