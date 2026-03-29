package arraytask;

public class Main {

    public static void main(String[] args) {

        String[][] array = {
                {"1", "2", "3", "4"},
                {"5", "6", "7", "8"},
                {"9", "10", "11", "12"},
                {"13", "14", "15", "16"}
        };

        try {
            int result = sumArray(array);
            System.out.println("Sum = " + result);

        } catch (MyArraySizeException e) {
            System.out.println("Size error: " + e.getMessage());

        } catch (MyArrayDataException e) {
            System.out.println("Data error: " + e.getMessage());
        }
    }

    public static int sumArray(String[][] array)
            throws MyArraySizeException, MyArrayDataException {

        // проверка размера
        if (array.length != 4) {
            throw new MyArraySizeException("Array must be 4x4");
        }

        for (int i = 0; i < array.length; i++) {
            if (array[i].length != 4) {
                throw new MyArraySizeException("Array must be 4x4");
            }
        }

        int sum = 0;

        // обход массива
        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 4; j++) {

                try {
                    sum += Integer.parseInt(array[i][j]);

                } catch (NumberFormatException e) {
                    throw new MyArrayDataException(
                            "Invalid data at [" + i + "][" + j + "]: " + array[i][j]
                    );
                }
            }
        }

        return sum;
    }
}