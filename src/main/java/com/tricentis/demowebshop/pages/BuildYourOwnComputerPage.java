package com.tricentis.demowebshop.pages;

import com.tricentis.demowebshop.utilities.Utility;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class BuildYourOwnComputerPage extends Utility {

    // Constructor → Initialize PageFactory elements
    public BuildYourOwnComputerPage() {
        PageFactory.initElements(driver, this);
    }

        @FindBy(xpath = "//h1[contains(text(),'Build your own computer')]")
    WebElement pageTitle;

    @FindBy(id = "product_attribute_1")
    WebElement processorDropDown;

    @FindBy(id = "product_attribute_2")
    WebElement ramDropDown;

    @FindBy(id = "product_attribute_3_7")
    WebElement hdd400GB;

    @FindBy(id = "product_attribute_3_6")
    WebElement hdd320GB;

    @FindBy(id = "product_attribute_4_8")
    WebElement osVistaHome;

    @FindBy(id = "product_attribute_4_9")
    WebElement osVistaPremium;

    @FindBy(id = "product_attribute_5_10")
    WebElement softwareMicrosoft;

    @FindBy(id = "product_attribute_5_11")
    WebElement softwareAcrobat;

    @FindBy(id = "product_attribute_5_12")
    WebElement softwareTotalCommander;

    @FindBy(id = "add-to-cart-button-1")
    WebElement addToCartButton;

    @FindBy(xpath = "//p[@class='content']")
    WebElement productAddedMessage;





    public String getPageTitleText() {
        return getTextFromElement(pageTitle);
    }


    public void selectProcessor(String processorName) {
        selectByVisibleTextFromDropDown(processorDropDown, processorName);
    }

    public void selectRam(String ramGB) {
        selectByVisibleTextFromDropDown(ramDropDown, ramGB);
    }


    public void selectHdd(String hDdGB) {
        if (hDdGB.equalsIgnoreCase("320 GB")) {
            clickOnElement(hdd320GB);
        } else if (hDdGB.equalsIgnoreCase("400 GB")) {
            clickOnElement(hdd400GB);
        }
    }


    public void selectOs(String oSName) {
        if (oSName.equalsIgnoreCase("Vista Home")) {
            clickOnElement(osVistaHome);
        } else if (oSName.equalsIgnoreCase("Vista Premium")) {
            clickOnElement(osVistaPremium);
        }
    }


    public void selectSoftware(String softwareName) {
        if (softwareName.equalsIgnoreCase("Microsoft Office")) {
            clickOnElement(softwareMicrosoft);
        } else if (softwareName.equalsIgnoreCase("Acrobat Reader")) {
            clickOnElement(softwareAcrobat);
        } else if (softwareName.equalsIgnoreCase("Total Commander")) {
            clickOnElement(softwareTotalCommander);
        }
    }


    public void clickAddToCart() {
        clickOnElement(addToCartButton);
    }


    public String getSuccessMessage() {
        return getTextFromElement(productAddedMessage);
    }
}
