package com.tricentis.demowebshop.pages;

import com.tricentis.demowebshop.utilities.Utility;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.CacheLookup;
import org.openqa.selenium.support.FindBy;

public class LoginPage extends Utility {
    // Email field
    @CacheLookup
    @FindBy(id = "Email")
    WebElement emailField;

    // Password field
    @CacheLookup
    @FindBy(id = "Password")
    WebElement passwordField;

    // Login button
    @CacheLookup
    @FindBy(xpath = "//input[@value='Log in']")
    WebElement loginButton;

    // Welcome message after successful login
    @CacheLookup
    @FindBy(xpath = "//h1[contains(text(),'Welcome')]")
    WebElement welcomeMessage;

    @CacheLookup
    @FindBy(xpath = "//a[normalize-space()='Log out']")
    WebElement logout;

    // Error message for invalid login
    @CacheLookup
    @FindBy(xpath = "//div[@class='message-error validation-summary-errors']")
    WebElement errorMessage;

    // Methods to interact with elements

    public void enterEmail(String email) {
        sendTextToElement(emailField, email);
    }

    public void enterPassword(String password) {
        sendTextToElement(passwordField, password);
    }

    public void clickLoginButton() {
        clickOnElement(loginButton);
    }

    public String getWelcomeText() {
        return getTextFromElement(welcomeMessage);
    }

    public String getErrorMessage() {
        return getTextFromElement(errorMessage);
    }
    public void clicklogoutButton() {
        clickOnElement(logout);
    }

}
