package tests.api.payloadbuilder;

import com.qa.automation.annotations.Failing;
import com.qa.automation.api.payloads.LoginScenarioPayloadBuilder;
import com.qa.automation.api.services.AuthService;
import com.qa.automation.constants.ExpectedMessages;
import org.testng.annotations.Test;

import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.not;
import static org.hamcrest.Matchers.blankOrNullString;
import static org.hamcrest.Matchers.startsWith;

public class LoginPayloadBuilderApiTest {

    @Test
    public void validLoginReturnsSuccess() {
        AuthService.login(LoginScenarioPayloadBuilder.BodyParams.ALL_FIELDS)
                .then()
                .statusCode(200)
                .body("token", startsWith(ExpectedMessages.DEMO_TOKEN_PREFIX))
                .body("name", equalTo(ExpectedMessages.STANDARD_USER_FULL_NAME));
    }

    @Test
    public void invalidPasswordIsUnauthorized() {
        AuthService.login(LoginScenarioPayloadBuilder.BodyParams.INVALID_PASSWORD)
                .then()
                .statusCode(401)
                .body("error", equalTo(ExpectedMessages.INVALID_USERNAME_OR_PASSWORD))
                .body("token", blankOrNullString());
    }

    @Test
    @Failing(issue = "AUTH-001", reason = ExpectedMessages.MISSING_USERNAME_KNOWN_ISSUE_REASON)
    public void missingUsernameIsUnauthorized() {
        AuthService.login(LoginScenarioPayloadBuilder.BodyParams.MISSING_USERNAME)
                .then()
                .statusCode(400)
                .body("error", equalTo(ExpectedMessages.INVALID_USERNAME_OR_PASSWORD))
                .body("error", not(blankOrNullString()));
    }
}
