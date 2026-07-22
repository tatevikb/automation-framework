package tests.api.model;

import com.qa.automation.api.models.Product;
import com.qa.automation.api.models.ProductsResponse;
import com.qa.automation.api.services.ProductService;
import org.testng.annotations.Test;

import static org.assertj.core.api.Assertions.assertThat;

public class ProductModelApiTest {

    @Test
    public void productsCanBeMappedToModel() {
        ProductsResponse response = ProductService.getProducts()
                .then()
                .statusCode(200)
                .extract()
                .as(ProductsResponse.class);

        assertThat(response.products()).isNotEmpty();
        assertThat(response.products())
                .extracting(Product::name)
                .doesNotContainNull();
        assertThat(response.products())
                .allSatisfy(product -> {
                    assertThat(product.id()).isPositive();
                    assertThat(product.name()).isNotBlank();
                    assertThat(product.category()).isNotBlank();
                    assertThat(product.price()).isPositive();
                    assertThat(product.stock()).isGreaterThanOrEqualTo(0);
                    assertThat(product.rating()).isBetween(
                            java.math.BigDecimal.ZERO,
                            java.math.BigDecimal.valueOf(5)
                    );
                });
    }
}
