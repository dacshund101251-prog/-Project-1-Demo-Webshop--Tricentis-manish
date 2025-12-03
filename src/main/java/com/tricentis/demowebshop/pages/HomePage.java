package com.tricentis.demowebshop.pages;

import com.tricentis.demowebshop.utilities.Utility;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import java.util.List;

public class HomePage extends Utility {



//    @CacheLookup
    @FindBy(linkText = "Log in")
    WebElement loginLink;
    public String loginLinkText(){
        return getTextFromElement(loginLink);

    }

//    @CacheLookup
    @FindBy(linkText = "Register")
    WebElement registerLink;

    @FindBy(css=".header-logo")
    WebElement logo;

    @FindBy(linkText="My account")
    WebElement myAccount;

    @FindBy(linkText="Logout")
    WebElement logout;

    @FindBy(xpath="//ul[@class='top-menu']/li/a")
    List<WebElement> menuItems;

    // Correct methods
    public void clickLoginLink() {
        clickOnElement(loginLink);
    }



    public void clickRegisterLink() {
        clickOnElement(registerLink);
    }

    // Correct dynamic menu click
    public void clickMenu(String menuName) {
        for (WebElement menu : menuItems) {
            if (menu.getText().equalsIgnoreCase(menuName)) {
                clickOnElement(menu);
                break;
            }
        }
    }

    public void clickLogoutLink() {
        clickOnElement(loginLink);
    }
}