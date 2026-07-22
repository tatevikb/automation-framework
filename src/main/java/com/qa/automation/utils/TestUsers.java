package com.qa.automation.utils;

import com.qa.automation.config.Configurations;

public final class TestUsers {
    private static final Credentials STANDARD_USER = new Credentials(
            Configurations.username(),
            Configurations.password()
    );

    private TestUsers() {
    }

    public static Credentials standardUser() {
        return STANDARD_USER;
    }
}
