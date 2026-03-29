package phonebook;

import java.util.*;

public class Main {

    public static void main(String[] args) {

        // ===== ЗАДАНИЕ 1 =====

        String[] words = {
                "java", "selenium", "qa", "java", "api",
                "test", "qa", "automation", "selenium", "code"
        };

        // Уникальные слова
        Set<String> uniqueWords = new HashSet<>(Arrays.asList(words));

        System.out.println("Unique words:");
        System.out.println(uniqueWords);

        // Подсчёт количества слов
        Map<String, Integer> wordCount = new HashMap<>();

        for (String word : words) {
            wordCount.put(word, wordCount.getOrDefault(word, 0) + 1);
        }

        System.out.println("\nWord frequency:");
        for (Map.Entry<String, Integer> entry : wordCount.entrySet()) {
            System.out.println(entry.getKey() + " -> " + entry.getValue());
        }

        //задание 2

        PhoneBook phoneBook = new PhoneBook();

        phoneBook.add("Ivanov", "111-111");
        phoneBook.add("Ivanov", "222-222");
        phoneBook.add("Petrov", "333-333");
        phoneBook.add("Sidorov", "444-444");

        System.out.println("\nPhone search:");

        System.out.println("Ivanov -> " + phoneBook.get("Ivanov"));
        System.out.println("Petrov -> " + phoneBook.get("Petrov"));
        System.out.println("Unknown -> " + phoneBook.get("Unknown"));
    }
}