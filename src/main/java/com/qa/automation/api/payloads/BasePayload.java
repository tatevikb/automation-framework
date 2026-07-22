package com.qa.automation.api.payloads;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Supplier;

public abstract class BasePayload<T extends Enum<T>> {
    protected static final String USERNAME = "username";
    protected static final String PASSWORD = "password";

    private final Map<T, Supplier<Map<String, Object>>> payloads = new ConcurrentHashMap<>();

    protected void register(T key, Supplier<Map<String, Object>> supplier) {
        payloads.put(key, supplier);
    }

    public Map<String, Object> build(T key) {
        return payloads.getOrDefault(key, BodyBuilder::empty).get();
    }
}
