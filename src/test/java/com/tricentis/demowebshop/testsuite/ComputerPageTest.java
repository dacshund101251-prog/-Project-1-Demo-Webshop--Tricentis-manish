package com.tricentis.demowebshop.testsuite;

import com.tricentis.demowebshop.pages.BuildYourOwnComputerPage;
import com.tricentis.demowebshop.pages.ComputerPage;
import com.tricentis.demowebshop.pages.DesktopsPage;
import com.tricentis.demowebshop.pages.HomePage;
import com.tricentis.demowebshop.utilities.Utility;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class ComputerPageTest extends Utility {

    HomePage home;
    ComputerPage computer;
    DesktopsPage desktops;
    BuildYourOwnComputerPage build;

    @BeforeMethod(alwaysRun = true)
    public void init(){
        home = new HomePage();
        computer = new ComputerPage();
        desktops = new DesktopsPage();
        build = new BuildYourOwnComputerPage();
    }

    @Test(groups = {"sanity", "regression"})
    public void verifyUserShouldNavigateToComputerPageSuccessfully() {
        home.clickMenu("Computers");
        Assert.assertEquals(computer.getPageTitleText(), "Computers");
    }

    @Test(groups = {"smoke", "regression"})
    public void verifyUserShouldNavigateToDesktopsPageSuccessfully() {
        home.clickMenu("Computers");
        computer.desktopLinkClick();
        Assert.assertEquals(desktops.getPageTitleText(), "Desktops");
    }

    @Test(groups = "regression")
    public void verifyThatUserShouldBuildYourOwnComputerAndAddToCartSuccessfully() {

        home.clickMenu("Computers");
        computer.desktopLinkClick();
        desktops.clickOnProduct("Build your own computer");

        build.selectProcessor("2.2 GHz Intel Pentium Dual-Core E2200");
        build.selectRam("2 GB");
        build.selectHdd("320");
        build.selectOs("Windows 7");
        build.selectSoftware("Office");

        build.clickAddToCart();

        Assert.assertTrue(build.getSuccessMessage()
                .contains("The product has been added to your shopping cart"));
    }
}