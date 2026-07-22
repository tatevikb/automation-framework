package com.qa.automation.api.services;

import com.qa.automation.api.client.ApiClient;
import com.qa.automation.api.models.LoginRequest;
import com.qa.automation.api.payloads.LoginScenarioPayloadBuilder;
import io.restassured.response.Response;

import java.util.Map;

import static com.qa.automation.api.endpoints.ApiEndpoints.LOGIN;

public final class AuthService {
    private static final LoginScenarioPayloadBuilder LOGIN_PAYLOADS = new LoginScenarioPayloadBuilder();

    private AuthService() {
    }

    public static Response login(LoginRequest request) {
        return ApiClient.post(LOGIN, request);
    }

    public static Response login(LoginScenarioPayloadBuilder.BodyParams bodyParams) {
        return ApiClient.post(LOGIN, LOGIN_PAYLOADS.build(bodyParams));
    }

    public static synchronized Response loginWithPayload(Map<String, Object> payload) {
        return ApiClient.post(LOGIN, payload);
    }
}
