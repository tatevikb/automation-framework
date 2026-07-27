package tests.ui;

import com.qa.automation.config.Configurations;
import com.qa.automation.driver.DriverManager;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import com.qa.automation.annotations.LoginAs;
import com.qa.automation.pages.LoginPage;
import com.qa.automation.pages.ProductsPage;

import java.lang.reflect.Method;
import java.util.Optional;

public abstract class BaseUiTest {
    private ProductsPage productsPage;

    @BeforeMethod(alwaysRun = true)
    public void setUp(Method method) {
        startBrowser();
        cleanBrowserState();
        loginIfRequired(method);
        beforeUiTest();
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        afterUiTest();
        closeBrowser();
    }

    protected void beforeUiTest() {
    }

    protected void afterUiTest() {
    }

    protected WebDriver driver() {
        return DriverManager.getDriver();
    }

    private void startBrowser() {
        DriverManager.getDriver();
    }

    private void cleanBrowserState() {
        WebDriver driver = driver();
        driver.get(Configurations.uiBaseUrl());
        driver.manage().deleteAllCookies();
        ((JavascriptExecutor) driver).executeScript("window.localStorage.clear(); window.sessionStorage.clear();");
        driver.get("about:blank");
    }

    private void closeBrowser() {
        DriverManager.quitDriver();
    }

    protected ProductsPage productsPage() {
        return productsPage;
    }

    private void loginIfRequired(Method method) {
        loginAnnotation(method).ifPresent(loginAs ->
                productsPage = new LoginPage()
                        .open()
                        .loginAs(loginAs.username(), loginAs.password())
                        .waitUntilLoaded()
        );
    }

    private Optional<LoginAs> loginAnnotation(Method method) {
        LoginAs annotation = method.getAnnotation(LoginAs.class);
        if (annotation != null) {
            return Optional.of(annotation);
        }
        return Optional.ofNullable(method.getDeclaringClass().getAnnotation(LoginAs.class));
    }
}
