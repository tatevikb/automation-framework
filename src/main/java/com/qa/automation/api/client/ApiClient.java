package com.qa.automation.api.client;

import com.qa.automation.api.requests.ApiRequest;
import io.restassured.response.Response;

public final class ApiClient {
    private ApiClient() {
    }

    public static Response get(String path) {
        return ApiRequest.jsonRequest()
                .when()
                .get(path);
    }

    public static Response post(String path, Object body) {
        return ApiRequest.jsonRequestWithBody(body)
                .when()
                .post(path);
    }
}
