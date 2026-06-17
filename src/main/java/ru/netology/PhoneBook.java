package ru.netology;

import java.util.HashMap;
import java.util.Map;
import java.util.TreeMap;

public class PhoneBook {

    private final Map<String, String> contacts = new TreeMap<>();;
    private final Map<String, String> numberToName = new HashMap<>();



    public int add(String name, String number) {
        if (!contacts.containsKey(name)) {
            contacts.put(name, number);
            numberToName.put(number, name);
        }
        return contacts.size();
    }

    public String findByNumber(String number) {
        return numberToName.get(number);
    }

    public String findByName(String name) {
        return contacts.get(name);
    }

    public void printAllNames() {
        for (String name : contacts.keySet()) {
            System.out.println(name);
        }
    }
}
