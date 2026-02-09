package com.dtac.automation.tests;

import com.dtac.automation.base.BaseTest;
import com.dtac.automation.pages.LoginPage;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

/**
 * Test cases for Dtac Login functionality
 */
public class LoginTests extends BaseTest {
    private LoginPage loginPage;

    @BeforeMethod
    public void initializePages() {
        loginPage = new LoginPage(driver);
    }

    @Test(priority = 1, description = "Verify login page is accessible")
    public void testLoginPageDisplay() {
        System.out.println("\n=== Test: Login Page Display ===");

        loginPage.clickGoToLogin();

        boolean isDisplayed = loginPage.isLoginPageDisplayed();
        Assert.assertTrue(isDisplayed, "Login page should be displayed");

        System.out.println("✓ Login page is displayed");
        captureScreenshot("login_page_displayed");
    }

    @Test(priority = 2, description = "Verify successful login with valid phone number")
    public void testSuccessfulLogin() {
        System.out.println("\n=== Test: Successful Login ===");

        String phoneNumber = getConfig("valid.phone.number");

        loginPage.login(phoneNumber);

        // Wait for navigation
        loginPage.waitFor(3);

        // Verify login success
        boolean isSuccessful = loginPage.isLoginSuccessful();
        Assert.assertTrue(isSuccessful, "Login should be successful with valid phone number");

        System.out.println("✓ Login successful with phone: " + phoneNumber);
        captureScreenshot("successful_login");
    }

    @Test(priority = 3, description = "Verify login with invalid phone number")
    public void testInvalidPhoneNumber() {
        System.out.println("\n=== Test: Invalid Phone Number ===");

        String invalidPhone = getConfig("invalid.phone.number");

        loginPage.login(invalidPhone);

        // Wait for response
        loginPage.waitFor(2);

        // Verify login fails (stays on login page or shows error)
        boolean isStillOnLoginPage = loginPage.isLoginPageDisplayed();
        Assert.assertTrue(isStillOnLoginPage, "Should stay on login page with invalid phone");

        System.out.println("✓ Login correctly rejected invalid phone number");
        captureScreenshot("invalid_phone_login");
    }
}
