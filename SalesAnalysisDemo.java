import java.io.File;
import java.io.IOException;
import java.util.Scanner;

/**
 * SalesAnalysisDemo:
 *  1) Prompts the user for the path to the SalesData file.
 *  2) Validates that the file exists.
 *  3) Creates a SalesAnalysis object and runs the analysis.
 *
 * @author Brendon Grepo, bgrepo@student.sdccd.edu
 * @version v1.0
 * @since 11/22/2025
 */
public class SalesAnalysisDemo {

    /**
     * Main entry point for the Sales Analysis program.
     *
     * @param args command-line arguments (not used)
     * @throws IOException if there is a problem reading the sales data file
     */
    public static void main(String[] args) throws IOException {
        Scanner keyboard = new Scanner(System.in);

        System.out.print("Enter the path to the SalesData.txt file: ");
        String filePath = keyboard.nextLine();

        File testFile = new File(filePath);

        //pit to ensure the file exists
        while (!testFile.exists()) {
            System.out.print("File not found. Please re-enter the path: ");
            filePath = keyboard.nextLine();
            testFile = new File(filePath);
        }

        SalesAnalysis analysis = new SalesAnalysis(filePath);
        analysis.processFile();
        analysis.writeOutput();

        keyboard.close();
    }
}