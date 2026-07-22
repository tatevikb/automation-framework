package com.qa.automation.api.payloads;

import com.qa.automation.utils.Credentials;
import com.qa.automation.utils.TestUsers;
import net.datafaker.Faker;

public class LoginScenarioPayloadBuilder extends BasePayload<LoginScenarioPayloadBuilder.BodyParams> {
    private static final Credentials STANDARD_USER = TestUsers.standardUser();
    private final Faker faker = new Faker();

    public enum BodyParams {
        ALL_FIELDS,
        INVALID_PASSWORD,
        MISSING_USERNAME,
        MISSING_PASSWORD,
        EMPTY_BODY
    }

    public LoginScenarioPayloadBuilder() {
        register(BodyParams.ALL_FIELDS, () -> new BodyBuilder()
                .set(USERNAME, STANDARD_USER.username())
                .set(PASSWORD, STANDARD_USER.password())
                .build());

        register(BodyParams.INVALID_PASSWORD, () -> new BodyBuilder()
                .set(USERNAME, STANDARD_USER.username())
                .set(PASSWORD, invalidPassword())
                .build());

        register(BodyParams.MISSING_USERNAME, () -> new BodyBuilder()
                .set(PASSWORD, STANDARD_USER.password())
                .build());

        register(BodyParams.MISSING_PASSWORD, () -> new BodyBuilder()
                .set(USERNAME, STANDARD_USER.username())
                .build());

        register(BodyParams.EMPTY_BODY, BodyBuilder::empty);
    }

    private String invalidPassword() {
        String password = faker.regexify("[A-Z][a-z]{5}[0-9]{3}!");
        return password.equals(STANDARD_USER.password()) ? password + "x" : password;
    }
}
