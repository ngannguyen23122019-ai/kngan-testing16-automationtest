package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class AmazonSearchResultPage extends BasePage {
    //private static final By IMAGE_RESULT = By.xpath("//div[@class='a-section aok-relative s-image-square-aspect']//img[@src='https://m.media-amazon.com/images/I/61aDwqK+l3L._AC_UL320_.jpg']");
    private static final By IMAGE_RESULT = By.xpath("(//div[@class='a-section aok-relative s-image-square-aspect'])[1]");
    private static final By ORIGINAL_PRICE = By.xpath("(//div[@class='a-section aok-inline-block'])[1]");
    private static final By PRICE = By.xpath("(//span[@class='a-price'])[3]");
    private static final By SEARCH_INPUT = By.xpath("//input[@id='twotabsearchtextbox']");
    private static final By CART = By.xpath("//a[@id='nav-cart']");
    private static final By PRODUCT_NAME = By.xpath("//span[text()='Unisex-Adult Samba Indoor Shoe']");
    private static final By PRODUCT_DILEVERY_INFO = By.xpath("(//div[@class='a-column a-span12'])[6]");
    private static final By BRAND_NAME = By.xpath("(//span[text()='adidas'])[1]");
    private static final By MEN_CHECKBOX = By.xpath("(//div[@class='a-checkbox a-checkbox-fancy s-navigation-checkbox aok-float-left'])[1]");
    private static final By SEARCH_RESULT_COUNT = By.xpath("//span[text()='1-48 of over 10,000 results for']");

    public AmazonSearchResultPage(WebDriver driver, WebDriverWait wait) {
        super(driver, wait);
    }


    public void highlightLocatorAmazon() throws InterruptedException {

        WebElement imageResult = driver.findElement(IMAGE_RESULT);

        highlight(imageResult);
        Thread.sleep(2000);
        unhighlight(imageResult);

        WebElement originalPrice = driver.findElement(ORIGINAL_PRICE);

        highlight(originalPrice);
        Thread.sleep(2000);
        unhighlight(originalPrice);

        WebElement price = driver.findElement(PRICE);

        highlight(price);
        Thread.sleep(2000);
        unhighlight(price);

        WebElement searchInput = driver.findElement(SEARCH_INPUT);

        highlight(searchInput);
        Thread.sleep(2000);
        unhighlight(searchInput);

        WebElement cart = driver.findElement(CART);

        highlight(cart);
        Thread.sleep(2000);
        unhighlight(cart);

        WebElement productName = driver.findElement(PRODUCT_NAME);

        highlight(productName);
        Thread.sleep(2000);
        unhighlight(productName);

        WebElement productDeleveryInfo = driver.findElement(PRODUCT_DILEVERY_INFO);

        highlight(productDeleveryInfo);
        Thread.sleep(2000);
        unhighlight(productDeleveryInfo);

        WebElement brandName = driver.findElement(BRAND_NAME);

        highlight(brandName);
        Thread.sleep(2000);
        unhighlight(brandName);

        WebElement menCheckBox = driver.findElement(MEN_CHECKBOX);

        highlight(menCheckBox);
        Thread.sleep(2000);
        unhighlight(menCheckBox);


        WebElement searchResultCount = driver.findElement(SEARCH_RESULT_COUNT);

        highlight(searchResultCount);
        Thread.sleep(2000);
        unhighlight(searchResultCount);
    }
}
