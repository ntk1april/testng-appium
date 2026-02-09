package com.dtac.automation.pages;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import org.openqa.selenium.WebElement;

/**
 * Page Object Model for Dtac Login
 * Flow: Click button to go to login page → Enter phone number → Click login
 * button
 */
public class LoginPage extends BasePage {

    // Button to navigate to login page (on home screen)
    @AndroidFindBy(id = "th.co.crie.tron2.android:id/btnLogin")
    private WebElement goToLoginButton;

    // Phone number input field
    @AndroidFindBy(id = "th.co.crie.tron2.android:id/etMsisdn")
    private WebElement phoneNumberField;

    // Login/Sign In button
    @AndroidFindBy(id = "th.co.crie.tron2.android:id/btnSignIn")
    private WebElement loginButton;

    // Success indicator (adjust based on actual app)
    @AndroidFindBy(xpath = "//android.widget.TextView[@resource-id=\"th.co.crie.tron2.android:id/tvOtpVer\"]")
    private WebElement successIndicator;

    public LoginPage(AndroidDriver driver) {
        super(driver);
    }

    /**
     * Click button to navigate to login page
     */
    public LoginPage clickGoToLogin() {
        clickElement(goToLoginButton);
        System.out.println("Clicked 'Go to Login' button");
        waitFor(2); // Wait for login page to load
        return this;
    }

    /**
     * Enter phone number
     */
    public LoginPage enterPhoneNumber(String phoneNumber) {
        enterText(phoneNumberField, phoneNumber);
        System.out.println("Entered phone number: " + phoneNumber);
        return this;
    }

    /**
     * Click login button
     */
    public void clickLoginButton() {
        clickElement(loginButton);
        System.out.println("Clicked login button");
    }

    /**
     * Complete login flow: Navigate to login → Enter phone → Click login
     */
    public void login(String phoneNumber) {
        clickGoToLogin();
        enterPhoneNumber(phoneNumber);
        clickLoginButton();
    }

    /**
     * Check if login was successful
     */
    public boolean isLoginSuccessful() {
        try {
            waitFor(3); // Wait for navigation
            return isElementDisplayed(successIndicator);
        } catch (Exception e) {
            return false;
        }
    }

    /**
     * Verify login page is displayed
     */
    public boolean isLoginPageDisplayed() {
        return isElementDisplayed(phoneNumberField) && isElementDisplayed(loginButton);
    }
}
