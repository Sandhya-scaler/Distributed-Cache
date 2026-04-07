package service;

import java.util.HashMap;
import java.util.Map;

public class DatabaseService {

    private final Map<String, String> database;

    public DatabaseService() {
        this.database = new HashMap<>();
    }

    public String get(String key) {
        return database.get(key);
    }

    public void put(String key, String value) {
        database.put(key, value);
    }
}