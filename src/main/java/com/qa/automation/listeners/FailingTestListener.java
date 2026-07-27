package com.qa.automation.listeners;

import com.qa.automation.annotations.Failing;
import com.qa.automation.driver.DriverManager;
import com.qa.automation.helpers.AllureAttachmentHelper;
import org.testng.ITestListener;
import org.testng.ITestResult;
import org.testng.Reporter;

import java.lang.reflect.Method;
import java.util.Optional;
import io.qameta.allure.Allure;

public class FailingTestListener implements ITestListener {

    @Override
    public void onTestFailure(ITestResult result) {
        failingAnnotation(result).ifPresent(failing -> {
            String message = message(result, failing, "Known failing test failed");
            Reporter.log(message, true);
            Allure.step(message);
        });
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        failingAnnotation(result).ifPresent(failing -> {
            String message = message(result, failing, "Test is marked @Failing but passed");
            Reporter.log(message, true);
            Allure.step(message);
        });
    }

    private Optional<Failing> failingAnnotation(ITestResult result) {
        Method method = result.getMethod().getConstructorOrMethod().getMethod();
        Failing annotation = method.getAnnotation(Failing.class);
        if (annotation != null) {
            return Optional.of(annotation);
        }
        return Optional.ofNullable(method.getDeclaringClass().getAnnotation(Failing.class));
    }

    private String message(ITestResult result, Failing failing, String status) {
        return String.format(
                "%s: %s | issue=%s | reason=%s",
                status,
                result.getMethod().getQualifiedName(),
                emptyValue(failing.issue()),
                emptyValue(failing.reason())
        );
    }

    private String emptyValue(String value) {
        return value == null || value.isBlank() ? "not provided" : value;
    }
}
