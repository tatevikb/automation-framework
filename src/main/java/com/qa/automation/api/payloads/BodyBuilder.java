package com.qa.automation.api.payloads;

import java.util.LinkedHashMap;
import java.util.Map;

public class BodyBuilder {
    private final Map<String, Object> body = new LinkedHashMap<>();

    public BodyBuilder set(String key, Object value) {
        body.put(key, value);
        return this;
    }

    public Map<String, Object> build() {
        return body;
    }

    public static Map<String, Object> empty() {
        return new LinkedHashMap<>();
    }
}
