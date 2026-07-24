package test;

import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.annotations.Test;
import pages.*;

public class TestRunner extends BaseTest {

    @Test
    public void testLocatorHrm() throws InterruptedException {

        LoginPage loginPage = new LoginPage(driver, wait);

        loginPage.login("Admin", "admin123");

        wait.until(ExpectedConditions.urlContains("dashboard"));

        HrmAdminPage hrmAdminPage = new HrmAdminPage(driver, wait);

        hrmAdminPage.highlightLocatorHrm();

    }

    @Test
    public void testLocatorAirbnb() throws InterruptedException{
        AirbnbHomePage airbnbHomePage = new AirbnbHomePage(driver,wait);
        airbnbHomePage.open();
        airbnbHomePage.highlightLocatorAirbnb();

    }

    @Test
    public void testLocatorAmazon() throws InterruptedException{
        AmazonHomePage amazonHomePage = new AmazonHomePage(driver,wait);
        amazonHomePage.searchResult("adidas");
        wait.until(ExpectedConditions.urlContains("adidas"));

        AmazonSearchResultPage amazonSearchResultPage = new AmazonSearchResultPage(driver,wait);
        amazonSearchResultPage.highlightLocatorAmazon();


    }


}