package tests.api.raw;

import com.qa.automation.api.services.ProductService;
import io.restassured.path.json.JsonPath;
import org.testng.annotations.Test;

import static org.assertj.core.api.Assertions.assertThat;

public class ProductRawResponseApiTest {

    @Test
    public void productsCanBeCheckedWithJsonPath() {
        JsonPath jsonPath = ProductService.getProducts()
                .then()
                .statusCode(200)
                .extract()
                .jsonPath();

        assertThat(jsonPath.getList("products")).hasSize(4);
        assertThat(jsonPath.getList("products.name", String.class))
                .allSatisfy(name -> assertThat(name).isNotBlank());
        assertThat(jsonPath.getList("products.stock", Integer.class))
                .allSatisfy(stock -> assertThat(stock).isGreaterThanOrEqualTo(0));
    }
}
