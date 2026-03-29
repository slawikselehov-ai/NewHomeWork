package csvtask;

import java.io.*;

public class CsvProcessor {

    private static final String DELIMITER = ";";

    // ===== SAVE =====
    public void save(AppData appData, String filePath) {

        try (PrintWriter writer = new PrintWriter(new FileWriter(filePath))) {

            // header
            writer.println(String.join(DELIMITER, appData.getHeader()));

            // data
            for (int[] row : appData.getData()) {
                for (int i = 0; i < row.length; i++) {
                    writer.print(row[i]);

                    if (i < row.length - 1) {
                        writer.print(DELIMITER);
                    }
                }
                writer.println();
            }

            System.out.println("Data saved successfully");

        } catch (IOException e) {
            System.out.println("Save error: " + e.getMessage());
        }
    }

    // ===== LOAD =====
    public AppData load(String filePath) {

        try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {

            // header
            String headerLine = reader.readLine();
            String[] header = headerLine.split(DELIMITER);

            // count rows
            int rowCount = 0;
            while (reader.readLine() != null) {
                rowCount++;
            }

            // reload file
            BufferedReader reader2 = new BufferedReader(new FileReader(filePath));
            reader2.readLine(); // skip header

            int[][] data = new int[rowCount][header.length];

            for (int i = 0; i < rowCount; i++) {

                String line = reader2.readLine();
                String[] parts = line.split(DELIMITER);

                for (int j = 0; j < parts.length; j++) {
                    data[i][j] = Integer.parseInt(parts[j]);
                }
            }

            System.out.println("Data loaded successfully");

            return new AppData(header, data);

        } catch (IOException e) {
            System.out.println("Load error: " + e.getMessage());
        }

        return null;
    }
}
