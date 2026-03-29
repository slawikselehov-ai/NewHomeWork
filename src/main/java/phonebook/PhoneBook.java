package phonebook;

import java.util.*;

public class PhoneBook {

    private Map<String, List<String>> phoneMap = new HashMap<>();

    // добавление номера
    public void add(String surname, String phone) {

        phoneMap.putIfAbsent(surname, new ArrayList<>());
        phoneMap.get(surname).add(phone);
    }

    // поиск по фамилии
    public List<String> get(String surname) {

        return phoneMap.getOrDefault(surname, new ArrayList<>());
    }
}