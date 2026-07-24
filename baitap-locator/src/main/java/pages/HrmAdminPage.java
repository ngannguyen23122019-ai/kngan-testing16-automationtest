package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class HrmAdminPage extends BasePage {
    private static final By ADMIN_MENU = By.xpath("//a//span[normalize-space()='Admin']");

    private static final By PIM_MENU = By.xpath("//a//span[normalize-space()='PIM']");

    private static final By LEAVE_MENU = By.xpath("//a//span[normalize-space()='Leave']");

    private static final By USER_INPUT = By.xpath("(//input[@class='oxd-input oxd-input--active'])[2]");

    private static final By USER_ROLE_SELECT = By.xpath("(//div[@class='oxd-select-text oxd-select-text--active'])[1]");

    private static final By ADMIN_OPTION = By.xpath("//div[@role='option']//span[text()='Admin']");

    private static final By ESS_OPTION = By.xpath("//div[@role='option']//span[text()='ESS']");

    private static final By EMPLOYEE_NAME =By.xpath("//div[@class='oxd-autocomplete-text-input oxd-autocomplete-text-input--active']");

    private static final By RESET_BUTTON = By.xpath("//button[@class='oxd-button oxd-button--medium oxd-button--ghost']");

    private static final By SEARCH_BUTTON = By.xpath("//button[@type='submit']");

    private static final By USERNAME_CELL = By.xpath("(//div[@class='oxd-table-cell oxd-padding-cell'])[8]");

    private static final By USERROLE_CELL = By.xpath("(//div[@class='oxd-table-cell oxd-padding-cell'])[9]");

//    private static final By MORE = By.linkText("More");

    private static final By USER_MANAGEMENT =By.xpath("(//span[@class='oxd-topbar-body-nav-tab-item'])[1]");

    private static final By DELETE_BUTTON=By.xpath("(//i[contains(@class,'bi-trash')]/parent::button)[2]");

    private static final By EDIT_BUTTON = By.xpath("(//i[contains(@class,'bi-pencil')]/parent::button)[2]");

    private static final By USERNAME_HEADER = By.xpath("//div[text()='User Role']");

    private static final By EMPLOYEENAME_HEADER = By.xpath("//div[text()='Employee Name']");

    private static final By BREADCRUMB = By.xpath("//div[@class='oxd-topbar-header-title']");

    private static final By SIDEBAR_TOGGLE = By.xpath("//i[contains(@class,'bi-chevron')]/parent::button");

    private static final By SEARCH_PANEL_TOGGLE = By.xpath("//i[contains(@class,'bi-caret')]/parent::button");

    private static final By ADD_BUTTON = By.xpath("//button[@class='oxd-button oxd-button--medium oxd-button--secondary']");

    public HrmAdminPage(WebDriver driver, WebDriverWait wait) {
        super(driver, wait);
    }

    public void highlightLocatorHrm() throws InterruptedException {

        WebElement adminMenu = driver.findElement(ADMIN_MENU);

        highlight(adminMenu);
        Thread.sleep(2000);
        unhighlight(adminMenu);


        WebElement pimMenu=driver.findElement(PIM_MENU);

        highlight(pimMenu);
        Thread.sleep(2000);
        unhighlight(pimMenu);

        WebElement leaveMenu=driver.findElement(LEAVE_MENU);

        highlight(leaveMenu);
        Thread.sleep(2000);
        unhighlight(leaveMenu);


        adminMenu.click();
        wait.until(ExpectedConditions.elementToBeClickable(USER_INPUT));

        WebElement userInput=driver.findElement(USER_INPUT);

        highlight(userInput);
        Thread.sleep(2000);
        unhighlight(userInput);


        WebElement userRoleSelect=driver.findElement(USER_ROLE_SELECT);

        highlight(userRoleSelect);
        Thread.sleep(2000);
        unhighlight(userRoleSelect);

        userRoleSelect.click();
        wait.until(ExpectedConditions.elementToBeClickable(ADMIN_OPTION));

        WebElement adminOption = driver.findElement(ADMIN_OPTION);
        highlight(adminOption);
        Thread.sleep(2000);
        unhighlight(adminOption);

        WebElement essOption = driver.findElement(ESS_OPTION);
        highlight(essOption);
        Thread.sleep(2000);
        unhighlight(essOption);

        WebElement employeeName = driver.findElement(EMPLOYEE_NAME);
        highlight(employeeName);
        Thread.sleep(2000);
        unhighlight(employeeName);

        WebElement reset = driver.findElement(RESET_BUTTON);
        highlight(reset);
        Thread.sleep(2000);
        unhighlight(reset);

        WebElement search = driver.findElement(SEARCH_BUTTON);
        highlight(search);
        Thread.sleep(2000);
        unhighlight(search);

//        WebElement more=driver.findElement(MORE);
//        more.click();

        WebElement userManagement = driver.findElement(USER_MANAGEMENT);
        highlight(userManagement);
        Thread.sleep(2000);
        unhighlight(userManagement);

        WebElement usernameCell = driver.findElement(USERNAME_CELL);
        highlight(usernameCell);
        Thread.sleep(2000);
        unhighlight(usernameCell);

        WebElement userRoleCell = driver.findElement(USERROLE_CELL);
        highlight(userRoleCell);
        Thread.sleep(2000);
        unhighlight(userRoleCell);


        WebElement deleteButton = driver.findElement(DELETE_BUTTON);
        highlight(deleteButton);
        Thread.sleep(2000);
        unhighlight(deleteButton);

        WebElement editButton = driver.findElement(EDIT_BUTTON);
        highlight(editButton);
        Thread.sleep(2000);
        unhighlight(editButton);


        WebElement usernameHeader = driver.findElement(USERNAME_HEADER);
        highlight(usernameHeader);
        Thread.sleep(2000);
        unhighlight(usernameHeader);

        WebElement employeeNameHeader = driver.findElement(EMPLOYEENAME_HEADER);
        highlight(employeeNameHeader);
        Thread.sleep(2000);
        unhighlight(employeeNameHeader);

        // 18. Breadcrumb
        WebElement breadcrumb = driver.findElement(BREADCRUMB);
        highlight(breadcrumb);
        Thread.sleep(2000);
        unhighlight(breadcrumb);

        // 19. Sidebar Toggle
        WebElement sidebarToggle = driver.findElement(SIDEBAR_TOGGLE);
        highlight(sidebarToggle);
        Thread.sleep(2000);
        unhighlight(sidebarToggle);

        // 20. Search Panel Toggle
        WebElement searchPanelToggle = driver.findElement(SEARCH_PANEL_TOGGLE);
        highlight(searchPanelToggle);
        Thread.sleep(2000);
        unhighlight(searchPanelToggle);



        WebElement addButton = driver.findElement(ADD_BUTTON);
        highlight(addButton);
        Thread.sleep(2000);
        unhighlight(addButton);





    }

}