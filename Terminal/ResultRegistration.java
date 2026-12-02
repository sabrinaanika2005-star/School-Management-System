
import java.util.ArrayList;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class ResultRegistration {

    private ArrayList<Result> results = new ArrayList<>();

    public ResultRegistration() {
        loadResults();
    }

    // Add Result
    public boolean addResult(Result result) {

        if (result.getMarks() < 0 || result.getMarks() > 100) {
            System.out.println("Marks must be between 0 and 100!");
            return false;
        }

        results.add(result);
        saveResults();

        System.out.println("Result Added Successfully!");
        return true;
    }

    // Load Results from File
    private void loadResults() {

        File file = new File("results.txt");

        if (!file.exists()) {
            return;
        }

        try {
            Scanner reader = new Scanner(file);

            while (reader.hasNextLine()) {

                String line = reader.nextLine();
                String[] data = line.split("\\|", -1);

                if (data.length == 3) {
                    try {
                        Result result = new Result(
                            Integer.parseInt(data[0]),
                            Integer.parseInt(data[1]),
                            Double.parseDouble(data[2])
                        );

                        results.add(result);

                    } catch (NumberFormatException e) {
                        System.out.println("Invalid result record skipped.");
                    }
                }
            }

            reader.close();

        } catch (IOException e) {
            System.out.println("Error loading result data.");
        }
    }

    // Save Results to File
    private void saveResults() {

        try {
            FileWriter writer = new FileWriter("results.txt");

            for (Result result : results) {

                writer.write(
                    result.getStudentId() + "|" +
                    result.getCourseId() + "|" +
                    result.getMarks() + "\n"
                );
            }

            writer.close();

        } catch (IOException e) {
            System.out.println("Error saving result data.");
        }
    }

    // Display All Results
    public void displayResults() {

        if (results.isEmpty()) {
            System.out.println("No results available.");
            return;
        }

        System.out.println("\n===== All Academic Results =====");

        for (Result result : results) {
            result.displayResult();
            System.out.println("--------------------");
        }
    }

    // Search Result by Student ID
    public void searchResult(int studentId) {

        boolean found = false;

        System.out.println("\n===== Student Academic Record =====");

        for (Result result : results) {

            if (result.getStudentId() == studentId) {
                result.displayResult();
                System.out.println("--------------------");
                found = true;
            }
        }

        if (!found) {
            System.out.println("No academic record found for this Student ID.");
        }
    }
}

