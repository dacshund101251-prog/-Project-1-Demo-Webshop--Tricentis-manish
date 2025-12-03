package com.tricentis.demowebshop.pages;

import com.tricentis.demowebshop.utilities.Utility;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import java.util.List;

public class RegisterPage extends Utility {

    public RegisterPage() {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    @FindBy(xpath = "//h1")
    WebElement pageTitle;

    @FindBy(xpath = "//input[@name='Gender']")
    List<WebElement> genderOptions;

    @FindBy(id = "FirstName")
    WebElement firstNameField;

    @FindBy(id = "LastName")
    WebElement lastNameField;

    @FindBy(id = "Email")
    WebElement emailField;

    @FindBy(id = "Password")
    WebElement passwordField;

    @FindBy(id = "ConfirmPassword")
    WebElement confirmPasswordField;

    @FindBy(id = "register-button")
    WebElement registerButton;

    @FindBy(css = ".field-validation-error")
    List<WebElement> errorMessages;

    @FindBy(xpath = "//div[contains(text(),'Your registration completed')]")
    WebElement registrationSuccessMessage;

    @FindBy(xpath = "//input[@value='Continue']")
    WebElement continueButton;

    public String getPageTitleText() {
        return getTextFromElement(pageTitle);
    }

    public void selectGender(String gender) {
        for (WebElement option : genderOptions) {
            if (option.getAttribute("value").equalsIgnoreCase(gender)) {
                clickOnElement(option);
                break;
            }
        }
    }

    public void enterFirstName(String firstName) {
        sendTextToElement(firstNameField, firstName);
    }

    public void enterLastName(String lastName) {
        sendTextToElement(lastNameField, lastName);
    }

    public void enterEmail(String email) {
        sendTextToElement(emailField, email);
    }

    public void enterPassword(String password) {
        sendTextToElement(passwordField, password);
    }

    public void enterConfirmPassword(String confPassword) {
        sendTextToElement(confirmPasswordField, confPassword);
    }

    public void clickRegisterButton() {
        clickOnElement(registerButton);
    }

    public String getErrorMessage(String field) {
        for (WebElement msg : errorMessages) {
            if (msg.getText().contains(field)) {
                return msg.getText();
            }
        }
        return null;
    }

    public String getRegistrationSuccessMessage() {
        return getTextFromElement(registrationSuccessMessage);
    }

    public void clickContinueButton() {
        clickOnElement(continueButton);
    }
}


