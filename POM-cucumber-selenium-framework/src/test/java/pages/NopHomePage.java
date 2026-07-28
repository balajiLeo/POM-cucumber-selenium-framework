package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.CacheLookup;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.WebDriverWait;
import utils.BaseDriverClass;

import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;

public class NopHomePage extends BaseDriverClass {

    @FindBy(id = "small-searchterms")
    @CacheLookup
    private WebElement searchBox;

    @FindBy(linkText = "Register")
    @CacheLookup
    private WebElement registerLink;

    @FindBy(linkText = "Log in")
    @CacheLookup
    private WebElement loginLink;

    @FindBy(linkText = "Computers")
    @CacheLookup
    private WebElement computersMenuItem;

    public NopHomePage(WebDriver driver, WebDriverWait wait) {
        super(driver, wait);
        PageFactory.initElements(driver, this);
    }

    /**
     * Checks that the given URL returns HTTP 200 OK.
     */
    public Boolean verifyHttpStatusOk(String urlString) {
        try {
            URL url = new URL(urlString);
            HttpURLConnection connection = (HttpURLConnection) url.openConnection();
            connection.setRequestMethod("GET");
            connection.connect();
            int responseCode = connection.getResponseCode();
            return responseCode == 200;
        } catch (IOException e) {
            e.printStackTrace();
            return false;
        }
    }

    public Boolean isSearchBoxVisible() {
        waitUntilElementVisible(searchBox);
        return searchBox.isDisplayed();
    }

    public Boolean isRegisterLinkPresent() {
        waitUntilElementVisible(registerLink);
        return registerLink.isDisplayed();
    }

    public Boolean isLoginLinkPresent() {
        waitUntilElementVisible(loginLink);
        return loginLink.isDisplayed();
    }

    public Boolean isComputersMenuItemPresent() {
        waitUntilElementVisible(computersMenuItem);
        return computersMenuItem.isDisplayed();
    }
}
