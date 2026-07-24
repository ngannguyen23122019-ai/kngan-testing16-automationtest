package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class AirbnbHomePage extends BasePage {
    private static final By LOGO_CYBERSOFT = By.xpath("//*[@id='root']/nav/div/a/span ");
    private static final By HOME_MENU = By.linkText("Home");
    private static final By ABOUT_MENU = By.linkText("About");
    private static final By ICON_ACCOUNT = By.xpath("//img[@class='h-10']");
    private static final By LOCATION = By.xpath("//div[@class='col-span-3  flex-1 px-6 py-3 flex flex-col justify-center items-center cursor-pointer ']");
    private static final By DATE = By.xpath("//div[@class='col-span-4 flex-1 smm:h-16 p-3 flex flex-col justify-center items-center cursor-pointer relative']");
    private static final By ADD_Guest = By.xpath("//div[@class='col-span-3 flex-1 p-3 flex justify-center items-center cursor-pointer relative gap-3']");
    private static final By INCREASE_GUEST = By.xpath("//button[.//div[text()='+']]");
    private static final By DECREASE_GUEST = By.xpath("//button[.//div[text()='-']]");
    private static final By CARD_HOCHIMINH = By.xpath("(//div[@class='ant-card ant-card-bordered ant-card-hoverable w-full flex items-center cursor-pointer hover:bg-gray-100 hover:scale-105 transition duration-300 ease-in-out css-zl9ks2'])[1]");
    private static final By CANTHO = By.xpath("//h2[text()='Cần Thơ']");
    private static final By ACCOMMODATION_TYPE = By.xpath("//button[text()='Loại nơi ở']");
    private static final By PRICE = By.xpath("//button[text()='Giá']");
    private static final By TEXT_DRIVINGTIME = By.xpath("(//p[@class='text-gray-700 text-sm'])[3]");
    public AirbnbHomePage(WebDriver driver, WebDriverWait wait) {
        super(driver, wait);
    }

    public void open() throws InterruptedException {
        String url = "https://demo5.cybersoft.edu.vn/";
        driver.get(url);
        wait.until(ExpectedConditions.visibilityOfElementLocated(LOGO_CYBERSOFT));
        Thread.sleep(5000);
    }

    public void highlightLocatorAirbnb() throws InterruptedException {

        WebElement logo = driver.findElement(LOGO_CYBERSOFT);

        highlight(logo);
        Thread.sleep(2000);
        unhighlight(logo);


        WebElement homeMenu = driver.findElement(HOME_MENU);

        highlight(homeMenu);
        Thread.sleep(2000);
        unhighlight(homeMenu);

        WebElement aboutMenu = driver.findElement(ABOUT_MENU);

        highlight(aboutMenu);
        Thread.sleep(2000);
        unhighlight(aboutMenu);

        WebElement iconAccount = driver.findElement(ICON_ACCOUNT);

        highlight(iconAccount);
        Thread.sleep(2000);
        unhighlight(iconAccount);

        WebElement location = driver.findElement(LOCATION);

        highlight(location);
        Thread.sleep(2000);
        unhighlight(location);

        WebElement date = driver.findElement(DATE);

        highlight(date);
        Thread.sleep(2000);
        unhighlight(date);

        WebElement addGuest = driver.findElement(ADD_Guest);

        highlight(addGuest);
        Thread.sleep(2000);
        unhighlight(addGuest);

        addGuest.click();
        wait.until(ExpectedConditions.elementToBeClickable(INCREASE_GUEST));

        WebElement increaseGuest = driver.findElement(INCREASE_GUEST);

        highlight(increaseGuest);
        Thread.sleep(2000);
        unhighlight(increaseGuest);

        WebElement decreaseGuest = driver.findElement(DECREASE_GUEST);

        highlight(decreaseGuest);
        Thread.sleep(2000);
        unhighlight(decreaseGuest);

        WebElement cardHoChiMinh = driver.findElement(CARD_HOCHIMINH);

        highlight(cardHoChiMinh);
        Thread.sleep(2000);
        unhighlight(cardHoChiMinh);

        WebElement canTho =driver.findElement(CANTHO);

        highlight(canTho);
        Thread.sleep(2000);
        unhighlight(canTho);

        WebElement accommodationType =driver.findElement(ACCOMMODATION_TYPE);

        highlight(accommodationType);
        Thread.sleep(4000);
        unhighlight(accommodationType);


        WebElement price =driver.findElement(PRICE);

        highlight(price);
        Thread.sleep(4000);
        unhighlight(price);


        WebElement textDrivingTime =driver.findElement(TEXT_DRIVINGTIME);

        highlight(textDrivingTime);
        Thread.sleep(2000);
        unhighlight(textDrivingTime);


    }
}
