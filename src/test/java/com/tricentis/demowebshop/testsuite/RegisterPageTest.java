package com.tricentis.demowebshop.testsuite;


import com.tricentis.demowebshop.pages.HomePage;
import com.tricentis.demowebshop.pages.RegisterPage;
import com.tricentis.demowebshop.utilities.Utility;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class RegisterPageTest extends Utility {

    HomePage homePage;
    RegisterPage registerPage;

    @BeforeMethod(alwaysRun = true)
    public void inIt() {
        homePage = new HomePage();
        registerPage = new RegisterPage();
    }

    public void verifyUserShouldNavigateToRegisterPageSuccessfully() {
        homePage.clickRegisterLink();
        Assert.assertEquals(registerPage.getPageTitleText(), "Register");
    }

    @Test(groups = {"sanity", "regression"})
    public void verifyMandatoryFieldErrors() {
        homePage.clickRegisterLink();
        registerPage.clickRegisterButton();

        Assert.assertEquals(registerPage.getErrorMessage("First name"), "First name is required.");
        Assert.assertEquals(registerPage.getErrorMessage("Last name"), "Last name is required.");
        Assert.assertEquals(registerPage.getErrorMessage("Email"), "Email is required.");
        Assert.assertEquals(registerPage.getErrorMessage("Password"), "Password is required.");
    }

    @Test(groups = {"smoke", "regression"})
    public void verifyThatUserShouldCreateAccountSuccessfully() {
        homePage.clickRegisterLink();

        registerPage.selectGender("Female");
        registerPage.enterFirstName("Manish");
        registerPage.enterLastName("Chauhan");
        registerPage.enterEmail("dacshund101251@gmail.com");
        registerPage.enterPassword("mann101251");
        registerPage.enterConfirmPassword("mann101251");
        registerPage.clickRegisterButton();

        Assert.assertEquals(registerPage.getRegistrationSuccessMessage(), "Your registration completed");
    }

}