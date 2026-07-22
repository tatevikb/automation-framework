package tests.api.schema;

import com.qa.automation.api.services.ProductService;
import org.testng.annotations.Test;

import static io.restassured.module.jsv.JsonSchemaValidator.matchesJsonSchemaInClasspath;

public class ProductSchemaApiTest {

    @Test
    public void productsMatchSchema() {
        ProductService.getProducts()
                .then()
                .statusCode(200)
                .body(matchesJsonSchemaInClasspath("schemas/products-schema.json"));
    }
}
