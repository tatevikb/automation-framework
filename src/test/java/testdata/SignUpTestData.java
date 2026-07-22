package testdata;

import org.testng.annotations.DataProvider;

public final class SignUpTestData {
    public static final String INVALID_EMAILS = "invalidEmails";

    private SignUpTestData() {
    }

    @DataProvider(name = INVALID_EMAILS)
    public static Object[][] invalidEmails() {
        return new Object[][]{
                {"plainaddress"},
                {"missing-at.example.com"},
                {"missing-domain@"},
                {"@missing-username.com"},
                {"student@example"}
        };
    }
}
