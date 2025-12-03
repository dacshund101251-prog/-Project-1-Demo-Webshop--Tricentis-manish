package com.tricentis.demowebshop.pages;

import com.tricentis.demowebshop.utilities.Utility;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import java.util.List;

public class DesktopsPage extends Utility {

//    public DesktopsPage(WebDriver driver) {
//        this.driver = driver;
//        PageFactory.initElements(driver, this);
//    }

    @FindBy(xpath = "//h1[normalize-space()='Desktops']")
    WebElement pageTitle;

    @FindBy(id = "products-orderby")
    WebElement sortByDropdown;

    @FindBy(id = "products-pagesize")
    WebElement displayDropdown;

    @FindBy(xpath = "//div[@class='product-item']//h2/a")
    List<WebElement> productList;

    public String getPageTitleText() {
        return getTextFromElement(pageTitle);
    }

    public void selectSortBy(String position) {
        selectByVisibleTextFromDropDown(sortByDropdown, position);
    }

    public void selectDisplay(String number) {
        selectByVisibleTextFromDropDown(displayDropdown, number);
    }

    public void clickOnProduct(String productName) {
        for (WebElement product : productList) {
            if (product.getText().equalsIgnoreCase(productName)) {
                clickOnElement(product);
                return;
            }
        }
        throw new RuntimeException("Product Not Found: " + productName);
    }
}