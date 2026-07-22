package tests.ui;

import com.qa.automation.constants.ExpectedMessages;
import com.qa.automation.pages.CartPage;
import com.qa.automation.pages.LoginPage;
import com.qa.automation.utils.Credentials;
import com.qa.automation.utils.TestUsers;
import org.testng.annotations.Test;

import static org.assertj.core.api.Assertions.assertThat;

public class CartUiTest extends BaseUiTest {

    @Test
    public void userCanAddProductToCart() {
        Credentials user = TestUsers.standardUser();

        CartPage cartPage = new LoginPage()
                .open()
                .loginAs(user.username(), user.password())
                .waitUntilLoaded()
                .addFirstProductToCart()
                .openCart();

        assertThat(cartPage.itemCount()).isEqualTo(1);
        assertThat(cartPage.total()).contains(ExpectedMessages.FIRST_PRODUCT_TOTAL);
        assertThat(cartPage.isCheckoutEnabled()).isTrue();
    }
}
