package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class AmazonHomePage extends BasePage {
    private static final By SEARCH_INPUT = By.xpath("//input[@id='twotabsearchtextbox']");
    private static final By BUTTON_SEARCH = By.xpath("//input[@id='nav-search-submit-button']");

    public AmazonHomePage(WebDriver driver, WebDriverWait wait) {
        super(driver, wait);
    }
    public void open(){
        String url ="https://www.amazon.com/";
        driver.get(url);
        wait.until(ExpectedConditions.visibilityOfElementLocated(SEARCH_INPUT));
    }
    public void enterDataSearch(String data) throws InterruptedException {
        WebElement searchInput = driver.findElement(SEARCH_INPUT);
        highlight(searchInput);
        searchInput.sendKeys(data);
        Thread.sleep(2000);
        unhighlight(searchInput);
    }

    public void clickSearchBtn() throws InterruptedException {
        WebElement searchBtn =driver.findElement(BUTTON_SEARCH);
        highlight(searchBtn);
        searchBtn.click();
        Thread.sleep(2000);
        unhighlight(searchBtn);
    }
    public void searchResult(String data) throws InterruptedException {
        open();
        enterDataSearch(data);
        clickSearchBtn();

    }
}
