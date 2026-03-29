
        package basics;

import java.util.Arrays;

public class Main {

    public static void main(String[] args) {

        // 1
        System.out.println(isSumInRange(7, 5));

        // 2
        checkNumber(0);

        // 3
        System.out.println(isNegative(-5));

        // 4
        printString("Hello QA", 3);

        // 5
        System.out.println(isLeapYear(2024));

        // 6
        int[] arr1 = {1,1,0,0,1,0,1,1,0,0};
        System.out.println(Arrays.toString(flipArray(arr1)));

        // 7
        System.out.println(Arrays.toString(fillArray(100)));

        // 8
        int[] arr2 = {1,5,3,2,11,4,5,2,4,8,9,1};
        System.out.println(Arrays.toString(multiplyLessThanSix(arr2)));

        // 9
        int[][] matrix = fillDiagonal(5);
        printMatrix(matrix);

        // 10
        System.out.println(Arrays.toString(createArray(5, 7)));
    }

    // 1
    public static boolean isSumInRange(int a, int b) {
        int sum = a + b;
        return sum >= 10 && sum <= 20;
    }

    // 2
    public static void checkNumber(int num) {
        if (num >= 0) {
            System.out.println("Positive");
        } else {
            System.out.println("Negative");
        }
    }

    // 3
    public static boolean isNegative(int num) {
        return num < 0;
    }

    // 4
    public static void printString(String text, int count) {
        for (int i = 0; i < count; i++) {
            System.out.println(text);
        }
    }

    // 5
    public static boolean isLeapYear(int year) {
        return (year % 4 == 0 && year % 100 != 0) || (year % 400 == 0);
    }

    // 6
    public static int[] flipArray(int[] arr) {
        for (int i = 0; i < arr.length; i++) {
            arr[i] = arr[i] == 0 ? 1 : 0;
        }
        return arr;
    }

    // 7
    public static int[] fillArray(int len) {
        int[] arr = new int[len];
        for (int i = 0; i < len; i++) {
            arr[i] = i + 1;
        }
        return arr;
    }

    // 8
    public static int[] multiplyLessThanSix(int[] arr) {
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] < 6) {
                arr[i] *= 2;
            }
        }
        return arr;
    }

    // 9
    public static int[][] fillDiagonal(int size) {
        int[][] matrix = new int[size][size];

        for (int i = 0; i < size; i++) {
            matrix[i][i] = 1;
        }

        return matrix;
    }

    public static void printMatrix(int[][] matrix) {
        for (int[] row : matrix) {
            System.out.println(Arrays.toString(row));
        }
    }

    // 10
    public static int[] createArray(int len, int initialValue) {
        int[] arr = new int[len];

        for (int i = 0; i < len; i++) {
            arr[i] = initialValue;
        }

        return arr;
    }
}