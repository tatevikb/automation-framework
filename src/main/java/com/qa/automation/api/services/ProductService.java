package com.qa.automation.api.services;

import com.qa.automation.api.client.ApiClient;
import io.restassured.response.Response;

import static com.qa.automation.api.endpoints.ApiEndpoints.PRODUCTS;

public final class ProductService {

    private ProductService() {
    }

    public static Response getProducts() {
        return ApiClient.get(PRODUCTS);
    }
}
