import java.io.File;
import java.io.IOException;
import java.util.Scanner;

/**
 * SalesAnalysis:
 *  1) Reads weekly sales data from a text file.
 *  2) Totals each week's sales and stores them in an array.
 *  3) Computes and prints weekly and overall sales statistics.
 *
 * @author Brendon Grepo, bgrepo@student.sdccd.edu
 * @version v1.0
 * @since 11/22/2025
 */
public class SalesAnalysis {

    /** Number of weeks in a month (and in the sales data file). */
    public static final int WEEKS_IN_MONTH = 4;

    /** Array that stores the total sales for each week. */
    private double[] weeklyNumber;

    /** Path/name of the input file that contains the weekly sales data. */
    private String inputFile;

    /** Tracks which element of weeklyNumber should be filled next. */
    private int lineNumber = 0;

    /**
     * Constructs a SalesAnalysis object for the given input file path.
     *
     * @param inputFilePath the path and name of the sales data file
     */
    public SalesAnalysis(String inputFilePath) {
        inputFile = inputFilePath;
        weeklyNumber = new double[WEEKS_IN_MONTH];
    }

    /**
     * Reads the input file line by line, splits each line into daily sales
     * values, and totals them into the weeklyNumber array.
     *
     * @throws IOException if there is a problem opening or reading the file
     */
    public void processFile() throws IOException {
        File salesFile = new File(inputFile);
        Scanner fileScanner = new Scanner(salesFile);

        while (fileScanner.hasNextLine()) {
            String line = fileScanner.nextLine();
            String[] dailySalesTokens = line.split(",");
            setArrayElement(dailySalesTokens);
        }

        fileScanner.close();
    }

    /**
     * Helper method that totals a week's worth of daily sales from the
     * provided String array and stores the total in weeklyNumber.
     *
     * @param dailySalesTokens an array of String values representing
     *                         daily sales for a single week
     */
    private void setArrayElement(String[] dailySalesTokens) {
        double weeklyTotal = 0.0;

        for (String dailySaleString : dailySalesTokens) {
            double dailySaleAmount = Double.parseDouble(dailySaleString);
            weeklyTotal += dailySaleAmount;
        }

        //defensive check in case file has more lines than expected
        if (lineNumber < weeklyNumber.length) {
            weeklyNumber[lineNumber] = weeklyTotal;
            lineNumber++;
        }
    }

    /**
     * Processes the weekly sales totals stored in weeklyNumber and prints
     * per-week information plus overall summary statistics.
     */
    public void writeOutput() {
        double totalSalesAllWeeks = 0.0;

        double minWeeklySales = weeklyNumber[0];
        double maxWeeklySales = weeklyNumber[0];
        int minWeekIndex = 0;
        int maxWeekIndex = 0;

        //per-week info and min/max detection
        for (int weekIndex = 0; weekIndex < weeklyNumber.length; weekIndex++) {
            double weeklySales = weeklyNumber[weekIndex];
            totalSalesAllWeeks += weeklySales;

            if (weeklySales < minWeeklySales) {
                minWeeklySales = weeklySales;
                minWeekIndex = weekIndex;
            }

            if (weeklySales > maxWeeklySales) {
                maxWeeklySales = weeklySales;
                maxWeekIndex = weekIndex;
            }

            double averageDailySales = weeklySales / 7.0;

            System.out.printf("Week%d Info%n", weekIndex + 1);
            System.out.printf("Total Sales: $%,.2f%n", weeklySales);
            System.out.printf("Avg Daily Sales for Week: $%,.2f%n",
                              averageDailySales);
        }

        //summary
        double averageWeeklySales = totalSalesAllWeeks / WEEKS_IN_MONTH;

        System.out.printf("Total Sales for all Weeks: $%,.2f%n",
                          totalSalesAllWeeks);
        System.out.printf("Avg Weekly Sales: $%,.2f%n", averageWeeklySales);
        System.out.printf("Week%d had the highest amount of sales%n",
                          maxWeekIndex + 1);
        System.out.printf("Week%d had the lowest amount of sales%n",
                          minWeekIndex + 1);
    }

    /**
     * Accessor used by tests or other classes.
     *
     * @return the array of weekly total sales
     */
    public double[] getWeeklyNumber() {
        return weeklyNumber;
    }
}