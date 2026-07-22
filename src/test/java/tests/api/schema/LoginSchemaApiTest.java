package tests.api.schema;

import com.qa.automation.api.payloads.LoginScenarioPayloadBuilder;
import com.qa.automation.api.services.AuthService;
import org.testng.annotations.Test;

import static io.restassured.module.jsv.JsonSchemaValidator.matchesJsonSchemaInClasspath;

public class LoginSchemaApiTest {

    @Test
    public void successfulLoginMatchesSchema() {
        AuthService.login(LoginScenarioPayloadBuilder.BodyParams.ALL_FIELDS)
                .then()
                .statusCode(200)
                .body(matchesJsonSchemaInClasspath("schemas/login-success-schema.json"));
    }
}
