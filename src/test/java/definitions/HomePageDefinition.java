package definitions;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.And;
import org.junit.Assert;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import pages.NopCommerceHomePage;
import utils.HttpUtils;

public class HomePageDefinition {
    private WebDriver driver;
    private WebDriverWait wait;
    private NopCommerceHomePage homePage;
    private final String baseUrl = "https://demo.nopcommerce.com";

    public HomePageDefinition() throws Exception {
        driver = Hooks.driver;
        wait = new WebDriverWait(driver, 5);
        homePage = new NopCommerceHomePage(driver, wait);
    }

    @Given("^User navigates to demo\.nopcommerce\.com home page$")
    public void userNavigatesToDemoNopcommerceComHomePage() throws Exception {
        int statusCode = HttpUtils.getStatusCode(baseUrl);
        Assert.assertEquals(200, statusCode);
        driver.get(baseUrl);
    }

    @When("^Page loads successfully within 5 seconds$")
    public void pageLoadsSuccessfullyWithin5Seconds() {
        wait.until(webDriver -> ((org.openqa.selenium.JavascriptExecutor) webDriver)
                .executeScript("return document.readyState").equals("complete"));
        Assert.assertTrue(homePage.verifyOnHomePage());
    }

    @Then("^Header is visible$")
    public void headerIsVisible() {
        Assert.assertTrue(homePage.verifyHeaderVisible());
    }

    @And("^Navigation menu items are visible and clickable$")
    public void navigationMenuItemsAreVisibleAndClickable() {
        Assert.assertTrue(homePage.verifyNavigationMenuVisibleAndClickable());
    }

    @And("^Footer is visible$")
    public void footerIsVisible() {
        Assert.assertTrue(homePage.verifyFooterVisible());
    }
}
