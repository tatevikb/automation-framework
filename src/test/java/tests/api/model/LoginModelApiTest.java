package tests.api.model;

import com.qa.automation.api.models.LoginRequest;
import com.qa.automation.api.models.LoginResponse;
import com.qa.automation.api.services.AuthService;
import com.qa.automation.constants.ExpectedMessages;
import com.qa.automation.utils.Credentials;
import com.qa.automation.utils.TestUsers;
import io.restassured.response.Response;
import net.datafaker.Faker;
import org.testng.annotations.Test;

import static org.assertj.core.api.Assertions.assertThat;

public class LoginModelApiTest {
    private final Faker faker = new Faker();

    @Test
    public void validLoginReturnsToken() {
        Credentials user = TestUsers.standardUser();
        LoginRequest request = new LoginRequest(user.username(), user.password());

        LoginResponse response = AuthService.login(request)
                .then()
                .statusCode(200)
                .extract()
                .as(LoginResponse.class);

        assertThat(response.token()).isNotBlank();
        assertThat(response.token()).startsWith(ExpectedMessages.DEMO_TOKEN_PREFIX);
        assertThat(response.name()).isNotBlank();
        assertThat(response.name()).isEqualTo(ExpectedMessages.STANDARD_USER_FULL_NAME);
    }

    @Test
    public void invalidPasswordIsUnauthorized() {
        Credentials user = TestUsers.standardUser();
        LoginRequest request = new LoginRequest(user.username(),
                faker.regexify("[A-Z][a-z]{5}[0-9]{3}!"));

        Response response = AuthService.login(request);

        response
                .then()
                .statusCode(401);

        assertThat(response.jsonPath().getString("error"))
                .isEqualTo(ExpectedMessages.INVALID_USERNAME_OR_PASSWORD);
    }
}
