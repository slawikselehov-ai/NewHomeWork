package tasks;

import java.util.*;
import java.util.stream.Collectors;

public class Main {

    public static void main(String[] args) {

        // 1. Чётные числа
        int[] numbers = new Random().ints(10, 1, 100).toArray();

        long evenCount = Arrays.stream(numbers)
                .filter(n -> n % 2 == 0)
                .count();

        System.out.println("Even numbers: " + evenCount);


        // 2. Коллекция строк
        List<String> list = Arrays.asList("Highload", "High", "Load", "Highload");

        // 2.1 сколько High
        long highCount = list.stream()
                .filter(s -> s.equals("High"))
                .count();

        System.out.println("High count: " + highCount);

        // 2.2 первый элемент
        String first = list.isEmpty() ? "0" : list.get(0);
        System.out.println("First: " + first);

        // 2.3 последний элемент
        String last = list.isEmpty() ? "0" : list.get(list.size() - 1);
        System.out.println("Last: " + last);


        // 3. Сортировка строк
        List<String> codes = new ArrayList<>(Arrays.asList("f10", "f15", "f2", "f4", "f4"));

        List<String> sorted = codes.stream()
                .sorted()
                .collect(Collectors.toList());

        String[] array = sorted.toArray(new String[0]);

        System.out.println("Sorted array: " + Arrays.toString(array));


        // 4. Студенты
        List<Student> students = Arrays.asList(
                new Student("Ivan", "M", 20),
                new Student("Anna", "F", 22),
                new Student("Petr", "M", 18),
                new Student("Oleg", "M", 27)
        );

        // 4.1 средний возраст мужчин
        double avgAge = students.stream()
                .filter(s -> s.gender.equals("M"))
                .mapToInt(s -> s.age)
                .average()
                .orElse(0);

        System.out.println("Avg male age: " + avgAge);

        // 4.2 призывники (18-27)
        List<String> army = students.stream()
                .filter(s -> s.age >= 18 && s.age <= 27)
                .map(s -> s.name)
                .collect(Collectors.toList());

        System.out.println("Army list: " + army);


        // 5. Логины от пользователя
        Scanner scanner = new Scanner(System.in);
        List<String> logins = new ArrayList<>();

        System.out.println("Enter logins:");

        while (true) {
            String input = scanner.nextLine();

            if (input.isEmpty()) break;

            logins.add(input);
        }

        System.out.println("Logins starting with 'f':");

        logins.stream()
                .filter(s -> s.startsWith("f"))
                .forEach(System.out::println);
    }
}