package com.qa.automation.api.utils;

import java.util.LinkedHashMap;
import java.util.Map;

public final class PayloadBuilderUtil {
    private PayloadBuilderUtil() {
    }

    public static synchronized Map<String, Object> build(Object... keysAndValues) {
        if (keysAndValues.length % 2 != 0) {
            throw new IllegalArgumentException("Payload keys and values must be paired.");
        }

        Map<String, Object> payload = new LinkedHashMap<>();
        for (int index = 0; index < keysAndValues.length; index += 2) {
            payload.put(String.valueOf(keysAndValues[index]), keysAndValues[index + 1]);
        }
        return payload;
    }
}
