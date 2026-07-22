package com.qa.automation.api.requests;

import com.qa.automation.config.Configurations;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;

public final class ApiRequest {
    private ApiRequest() {
    }

    public static RequestSpecification jsonRequest() {
        return RestAssured.given()
                .baseUri(Configurations.apiBaseUrl())
                .contentType(ContentType.JSON)
                .accept(ContentType.JSON);
    }

    public static RequestSpecification jsonRequestWithBody(Object body) {
        return jsonRequest()
                .body(body);
    }
}
