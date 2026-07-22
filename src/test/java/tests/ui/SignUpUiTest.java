package tests.ui;

import com.qa.automation.constants.ExpectedMessages;
import com.qa.automation.pages.SignUpPage;
import org.testng.annotations.Test;
import testdata.SignUpTestData;

import static org.assertj.core.api.Assertions.assertThat;

public class SignUpUiTest extends BaseUiTest {

    @Test(dataProvider = SignUpTestData.INVALID_EMAILS, dataProviderClass = SignUpTestData.class)
    public void invalidEmailShowsValidationMessage(String email) {
        String message = new SignUpPage()
                .open()
                .signUpExpectingMessage("Student QA", email, "Password123!")
                .message();

        assertThat(message).isEqualTo(ExpectedMessages.INVALID_EMAIL_ADDRESS);
    }
}
