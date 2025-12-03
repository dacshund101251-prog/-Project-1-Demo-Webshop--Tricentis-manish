package com.tricentis.demowebshop.testsuite;

import com.tricentis.demowebshop.pages.HomePage;
import com.tricentis.demowebshop.pages.LoginPage;
import com.tricentis.demowebshop.testbase.BaseTest;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;


public class LoginPageTest extends BaseTest {
    HomePage homePage;
    LoginPage loginPage;

    @BeforeMethod(alwaysRun = true)
    public void inIt() {
        homePage = new HomePage();
        loginPage = new LoginPage();
    }


    @Test(groups = {"sanity", "regression"})
    public void verifyUserShouldNavigateToLoginPageSuccessfully() {
        homePage.clickLoginLink();
        String expectedText = "Welcome, Please Sign In!";
        String actualText = loginPage.getWelcomeText();
        Assert.assertEquals(actualText, expectedText, "Login page not displayed");
    }

    @Test(groups = {"smoke", "regression"})
    public void verifyErrorMessageWithInvalidCredentials() {
        homePage.clickLoginLink();
        loginPage.enterEmail("prime1234567@gmail.com");
        loginPage.enterPassword("prime1234");
        loginPage.clickLoginButton();
        String expectedMessage = "Login was unsuccessful. Please correct the errors and try again.\n" +
                "No customer account found";
        String actualMessage = loginPage.getErrorMessage();
        Assert.assertEquals(actualMessage, expectedMessage);


    }

    @Test(groups = "regression")
    public void verifyThatUserShouldLogInSuccessfullyWithValidCredentials() {
        homePage.clickLoginLink();
        loginPage.enterEmail("dacshund101251@gmail.com");
        loginPage.enterPassword("mann101251");
        loginPage.clickLoginButton();
        String expectedMessage = "Welcome, Please Sign In!";
        String actualMessage = loginPage.getWelcomeText();
        Assert.assertEquals(actualMessage, expectedMessage);


    }

    @Test(groups =  "regression")
    public void verifyThatUserShouldLogOutSuccessfully() {
        homePage.clickLoginLink();
        loginPage.enterEmail("dacshund101251@gmail.com");
        loginPage.enterPassword("mann101251");
        loginPage.clickLoginButton();
        homePage.clickLogoutLink();

        // Verify Login link is visible again
        Assert.assertEquals(homePage.loginLinkText(),"Log in", "Login link is not displayed after logout");
    }
}










