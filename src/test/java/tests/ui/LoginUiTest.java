package tests.ui;

import com.qa.automation.annotations.LoginAs;
import com.qa.automation.constants.ExpectedMessages;
import com.qa.automation.pages.LoginPage;
import com.qa.automation.pages.ProductsPage;
import com.qa.automation.utils.Credentials;
import com.qa.automation.utils.TestUsers;
import net.datafaker.Faker;
import org.testng.annotations.Test;

import static org.assertj.core.api.Assertions.assertThat;

public class LoginUiTest extends BaseUiTest {
    private final Faker faker = new Faker();

    @Test
    public void validUserCanLogin() {
        Credentials user = TestUsers.standardUser();

        ProductsPage productsPage = new LoginPage()
                .open()
                .loginAs(user.username(), user.password())
                .waitUntilLoaded();

        assertThat(productsPage.productCount()).isGreaterThan(0);
    }

    @Test
    public void userCanSearchProducts() {
        Credentials user = TestUsers.standardUser();

        ProductsPage productsPage = new LoginPage()
                .open()
                .loginAs(user.username(), user.password())
                .waitUntilLoaded()
                .search("hoodie");

        //assertThat(productsPage.productCount()).isEqualTo(1);
        assertThat(productsPage.productCount()).isEqualTo(999);
    }

    @Test
    public void invalidPasswordShowsError() {
        Credentials user = TestUsers.standardUser();

        String errorMessage = new LoginPage()
                .open()
                .loginExpectingError(user.username(), faker.regexify("[A-Z][a-z]{5}[0-9]{3}!"))
                .errorMessage();

        assertThat(errorMessage).isEqualTo(ExpectedMessages.INVALID_USERNAME_OR_PASSWORD);
    }

    @Test
    @LoginAs(username = "standard_user", password = "password123")
    public void specificUserCanSearchProducts() {
        ProductsPage productsPage = productsPage()
                .search("hoodie");

        assertThat(productsPage.productCount()).isEqualTo(1);
    }
}
