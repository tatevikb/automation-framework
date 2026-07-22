package tests.api.generic;

import com.qa.automation.api.services.AuthService;
import com.qa.automation.api.utils.PayloadBuilderUtil;
import com.qa.automation.constants.ExpectedMessages;
import com.qa.automation.utils.Credentials;
import com.qa.automation.utils.TestUsers;
import io.restassured.response.Response;
import net.datafaker.Faker;
import org.testng.annotations.Test;

import static org.assertj.core.api.Assertions.assertThat;

public class LoginGenericPayloadApiTest {
    private final Faker faker = new Faker();

    @Test
    public void validLoginReturnsSuccess() {
        Credentials user = TestUsers.standardUser();

        Response response = AuthService.loginWithPayload(PayloadBuilderUtil.build(
                "username", user.username(),
                "password", user.password()
        ));

        response
                .then()
                .statusCode(200);

        assertThat(response.jsonPath().getString("token"))
                .startsWith(ExpectedMessages.DEMO_TOKEN_PREFIX)
                .contains(user.username());
        assertThat(response.jsonPath().getString("name")).isEqualTo(ExpectedMessages.STANDARD_USER_FULL_NAME);
    }

    @Test
    public void invalidPasswordIsUnauthorized() {
        Credentials user = TestUsers.standardUser();

        Response response = AuthService.loginWithPayload(PayloadBuilderUtil.build(
                "username", user.username(),
                "password", faker.regexify("[A-Z][a-z]{5}[0-9]{3}!")
        ));

        response
                .then()
                .statusCode(401);

        assertThat(response.jsonPath().getString("error"))
                .isEqualTo(ExpectedMessages.INVALID_USERNAME_OR_PASSWORD);
    }
}
