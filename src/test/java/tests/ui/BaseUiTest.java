package tests.ui;

import com.qa.automation.config.Configurations;
import com.qa.automation.driver.DriverManager;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

public abstract class BaseUiTest {

    @BeforeMethod(alwaysRun = true)
    public void setUp() {
        startBrowser();
        cleanBrowserState();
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
}
