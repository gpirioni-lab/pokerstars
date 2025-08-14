package com.geocomply.client;

import java.util.HashMap;
import java.util.Set;

public class CustomFields {
    private HashMap<String, String> getCode;

    public CustomFields() {
        this.getCode = null;
        this.getCode = new HashMap<>();
    }

    public void clear() {
        this.getCode.clear();
    }

    public String get(String str) {
        return this.getCode.get(str);
    }

    public HashMap<String, String> getCustomFields() {
        return this.getCode;
    }

    public Set<String> keySet() {
        return this.getCode.keySet();
    }

    public String put(String str, String str2) {
        return this.getCode.put(str, str2);
    }

    public String remove(String str) {
        return this.getCode.remove(str);
    }
}
