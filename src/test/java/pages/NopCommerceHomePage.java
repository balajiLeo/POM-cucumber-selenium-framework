package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.CacheLookup;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.WebDriverWait;
import utils.BaseDriverClass;

public class NopCommerceHomePage extends BaseDriverClass {

    @FindBy(css = ".nop-logo")
    @CacheLookup
    private WebElement logo;

    @FindBy(css = ".menu-main-menu")
    @CacheLookup
    private WebElement navigationMenu;

    @FindBy(css = ".footer-content")
    @CacheLookup
    private WebElement footerContent;

    public NopCommerceHomePage(WebDriver driver, WebDriverWait wait) {
        super(driver, wait);
        PageFactory.initElements(driver, this);
    }

    public Boolean verifyOnHomePage() {
        return verifyHeaderVisible();
    }

    public Boolean verifyHeaderVisible() {
        waitUntilElementVisible(logo);
        return logo.isDisplayed();
    }

    public Boolean verifyNavigationMenuVisibleAndClickable() {
        waitUntilElementVisible(navigationMenu);
        // Simple visibility and enabled check; clickability inferred by isEnabled()
        return navigationMenu.isDisplayed() && navigationMenu.isEnabled();
    }

    public Boolean verifyFooterVisible() {
        waitUntilElementVisible(footerContent);
        return footerContent.isDisplayed();
    }
}
