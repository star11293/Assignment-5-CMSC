/*
 * Class: CMSC203 Computer Science I
 * Instructor: Prof. Thai
 * Description: Static methods for working with a ragged 2D array of sales
 *     (totals, average, row/column totals, highest and lowest).
 * Due: 11/28/2026
 * Platform/compiler: Eclipse, Java (JDK 25)
 * I pledge that I have completed the programming assignment independently.
 * I have not copied the code from a student or any source.
 * I have not given my code to any student.
 * Print your Name here: Akene Crosse
 */

/**
 * Utility methods for ragged 2D sales arrays. Each row is a department
 * and each column is a day. Rows can be different lengths.
 */
public class SalesDataUtility {

    /**
     * Adds up every sale in the array.
     *
     * @param data the sales data
     * @return the total of all sales
     */
    public static double getTotal(double[][] data) {
        double total = 0;
        for (int r = 0; r < data.length; r++) {
            for (int c = 0; c < data[r].length; c++) {
                total += data[r][c];
            }
        }
        return total;
    }

    /**
     * Finds the average of every sale in the array.
     *
     * @param data the sales data
     * @return the average sale, or 0 if there are no sales
     */
    public static double getAverage(double[][] data) {
        int count = 0;
        for (int r = 0; r < data.length; r++) {
            count += data[r].length;
        }
        if (count == 0) {
            return 0;
        }
        return getTotal(data) / count;
    }

    /**
     * Adds up one row (one department).
     *
     * @param data the sales data
     * @param row  which row
     * @return the row total, or 0 if the row doesn't exist
     */
    public static double getRowTotal(double[][] data, int row) {
        if (row < 0 || row >= data.length) {
            return 0;
        }
        double total = 0;
        for (int c = 0; c < data[row].length; c++) {
            total += data[row][c];
        }
        return total;
    }

    /**
     * Adds up one column (one day). Rows that are too short to have
     * that column are skipped.
     *
     * @param data the sales data
     * @param col  which column
     * @return the column total
     */
    public static double getColumnTotal(double[][] data, int col) {
        double total = 0;
        for (int r = 0; r < data.length; r++) {
            if (col >= 0 && col < data[r].length) {  // skip short rows
                total += data[r][col];
            }
        }
        return total;
    }

    /**
     * Finds the highest sale in one row.
     *
     * @param data the sales data
     * @param row  which row
     * @return the highest value, or 0 if the row is empty or doesn't exist
     */
    public static double getHighestInRow(double[][] data, int row) {
        if (row < 0 || row >= data.length || data[row].length == 0) {
            return 0;
        }
        double highest = data[row][0];
        for (int c = 1; c < data[row].length; c++) {
            if (data[row][c] > highest) {
                highest = data[row][c];
            }
        }
        return highest;
    }

    /**
     * Finds the lowest sale in one row.
     *
     * @param data the sales data
     * @param row  which row
     * @return the lowest value, or 0 if the row is empty or doesn't exist
     */
    public static double getLowestInRow(double[][] data, int row) {
        if (row < 0 || row >= data.length || data[row].length == 0) {
            return 0;
        }
        double lowest = data[row][0];
        for (int c = 1; c < data[row].length; c++) {
            if (data[row][c] < lowest) {
                lowest = data[row][c];
            }
        }
        return lowest;
    }

    /**
     * Finds the highest sale in the whole array.
     *
     * @param data the sales data
     * @return the highest value, or 0 if there are no sales
     */
    public static double getHighestInArray(double[][] data) {
        boolean found = false;
        double highest = 0;
        for (int r = 0; r < data.length; r++) {
            for (int c = 0; c < data[r].length; c++) {
                if (!found || data[r][c] > highest) {
                    highest = data[r][c];
                    found = true;
                }
            }
        }
        return highest;
    }

    /**
     * Finds the lowest sale in the whole array.
     *
     * @param data the sales data
     * @return the lowest value, or 0 if there are no sales
     */
    public static double getLowestInArray(double[][] data) {
        boolean found = false;
        double lowest = 0;
        for (int r = 0; r < data.length; r++) {
            for (int c = 0; c < data[r].length; c++) {
                if (!found || data[r][c] < lowest) {
                    lowest = data[r][c];
                    found = true;
                }
            }
        }
        return lowest;
    }

    /**
     * Finds the length of the longest row, which is how many
     * columns there are.
     *
     * @param data the sales data
     * @return the number of columns in the longest row
     */
    public static int getMaxColumns(double[][] data) {
        int max = 0;
        for (int r = 0; r < data.length; r++) {
            if (data[r].length > max) {
                max = data[r].length;
            }
        }
        return max;
    }
}
