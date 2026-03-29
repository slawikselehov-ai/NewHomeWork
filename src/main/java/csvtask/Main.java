package csvtask;

import java.util.Arrays;

public class Main {

    public static void main(String[] args) {

        CsvProcessor processor = new CsvProcessor();

        String[] header = {"id", "age", "salary"};

        int[][] data = {
                {1, 25, 1000},
                {2, 30, 1500},
                {3, 22, 1200}
        };

        AppData appData = new AppData(header, data);

        String filePath = "data.csv";

        // SAVE
        processor.save(appData, filePath);

        // LOAD
        AppData loaded = processor.load(filePath);

        System.out.println("Header: " + Arrays.toString(loaded.getHeader()));
        System.out.println("Data:");

        for (int[] row : loaded.getData()) {
            System.out.println(Arrays.toString(row));
        }
    }
}