/*
 * Class: CMSC203 Computer Science I
 * Instructor: Prof. Thai
 * Description: JUnit 5 tests for every SalesDataUtility method, plus
 *     reading and writing files with SalesFileIO.
 * Due: 11/28/2026
 * Platform/compiler: Eclipse, Java (JDK 25)
 * I pledge that I have completed the programming assignment independently.
 * I have not copied the code from a student or any source.
 * I have not given my code to any student.
 * Print your Name here: Akene Crosse
 */

import static org.junit.jupiter.api.Assertions.*;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.PrintWriter;
import java.nio.file.Files;
import java.nio.file.Path;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

/**
 * Student tests using my own ragged arrays.
 */
public class SalesDataUtilityJUnitStudentTest {

    private double[][] sales;   // 3 departments, different lengths
    private double[][] empty;   // no rows at all

    @TempDir
    Path tempDir;               // JUnit makes a temp folder for the file tests

    @BeforeEach
    public void setUp() {
        sales = new double[][] {
            {120.0, 80.5, 45.25, 300.0},
            {60.0},
            {210.0, 15.75}
        };
        empty = new double[0][];
    }

    @AfterEach
    public void tearDown() {
        sales = null;
        empty = null;
    }

    /** Total adds every value. */
    @Test
    public void testGetTotal() {
        assertEquals(831.5, SalesDataUtility.getTotal(sales), 0.001);
        assertEquals(0.0, SalesDataUtility.getTotal(empty), 0.001);
    }

    /** Average divides by how many values there are (7), not rows. */
    @Test
    public void testGetAverage() {
        assertEquals(831.5 / 7, SalesDataUtility.getAverage(sales), 0.001);
        assertEquals(0.0, SalesDataUtility.getAverage(empty), 0.001);
    }

    /** Row totals, including a one-value row. */
    @Test
    public void testGetRowTotal() {
        assertEquals(545.75, SalesDataUtility.getRowTotal(sales, 0), 0.001);
        assertEquals(60.0, SalesDataUtility.getRowTotal(sales, 1), 0.001);
        assertEquals(225.75, SalesDataUtility.getRowTotal(sales, 2), 0.001);
    }

    /** Column totals skip rows that are too short. */
    @Test
    public void testGetColumnTotal() {
        assertEquals(390.0, SalesDataUtility.getColumnTotal(sales, 0), 0.001);  // 120 + 60 + 210
        assertEquals(96.25, SalesDataUtility.getColumnTotal(sales, 1), 0.001);  // 80.5 + 15.75
        assertEquals(45.25, SalesDataUtility.getColumnTotal(sales, 2), 0.001);  // row 0 only
        assertEquals(300.0, SalesDataUtility.getColumnTotal(sales, 3), 0.001);  // row 0 only
        assertEquals(0.0, SalesDataUtility.getColumnTotal(sales, 4), 0.001);    // no row has it
    }

    /** Highest and lowest in each row. */
    @Test
    public void testHighestAndLowestInRow() {
        assertEquals(300.0, SalesDataUtility.getHighestInRow(sales, 0), 0.001);
        assertEquals(45.25, SalesDataUtility.getLowestInRow(sales, 0), 0.001);
        assertEquals(60.0, SalesDataUtility.getHighestInRow(sales, 1), 0.001);  // one value
        assertEquals(60.0, SalesDataUtility.getLowestInRow(sales, 1), 0.001);
        assertEquals(210.0, SalesDataUtility.getHighestInRow(sales, 2), 0.001);
        assertEquals(15.75, SalesDataUtility.getLowestInRow(sales, 2), 0.001);
    }

    /** Highest and lowest in the whole array, even when they're in different rows. */
    @Test
    public void testHighestAndLowestInArray() {
        assertEquals(300.0, SalesDataUtility.getHighestInArray(sales), 0.001);
        assertEquals(15.75, SalesDataUtility.getLowestInArray(sales), 0.001);

        // all negative numbers - makes sure highest doesn't just start at 0
        double[][] refunds = {{-5.0, -2.5}, {-10.0}};
        assertEquals(-2.5, SalesDataUtility.getHighestInArray(refunds), 0.001);
        assertEquals(-10.0, SalesDataUtility.getLowestInArray(refunds), 0.001);
    }

    /** Reading a file builds a ragged array and skips blank lines. */
    @Test
    public void testReadSalesData() throws Exception {
        File file = tempDir.resolve("test_sales.txt").toFile();
        PrintWriter pw = new PrintWriter(file);
        pw.println("100.50 200.75 150.00");
        pw.println("80.00 90.00");
        pw.println("");
        pw.println("220.10 130.50 300.00 50.25");
        pw.close();

        double[][] data = SalesFileIO.readSalesData(file.getPath());
        assertEquals(3, data.length);
        assertEquals(3, data[0].length);
        assertEquals(2, data[1].length);
        assertEquals(4, data[2].length);
        assertEquals(1322.10, SalesDataUtility.getTotal(data), 0.001);
    }

    /** A missing file throws FileNotFoundException. */
    @Test
    public void testReadMissingFile() {
        assertThrows(FileNotFoundException.class,
                () -> SalesFileIO.readSalesData("no_such_file.txt"));
    }

    /** The summary file has the right lines in it. */
    @Test
    public void testWriteSummary() throws Exception {
        Path out = tempDir.resolve("summary.txt");
        SalesFileIO.writeSummary(out.toString(), sales);
        String text = Files.readString(out);
        assertTrue(text.contains("Total sales: 831.50"));
        assertTrue(text.contains("Row 1 total: 60.00"));
        assertTrue(text.contains("Column 3 total: 300.00"));
        assertTrue(text.contains("Programmer: Akene Crosse"));
    }
}
