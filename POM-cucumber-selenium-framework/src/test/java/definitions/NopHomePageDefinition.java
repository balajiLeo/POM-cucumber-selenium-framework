package definitions;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.Assert;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

import pages.NopHomePage;

public class NopHomePageDefinition {
    private WebDriver driver;
    private WebDriverWait wait;
    private NopHomePage nopHomePage;

    public NopHomePageDefinition() throws Exception {
        driver = Hooks.driver;
        wait = new WebDriverWait(driver, 5);
        nopHomePage = new NopHomePage(driver, wait);
    }

    @Given("^User navigates to NopCommerce home page$")
    public void userNavigatesToNopCommerceHomePage() {
        String url = "https://demo.nopcommerce.com/";
        driver.get(url);
    }

    @When("^Page loads and status code is 200 OK$")
    public void pageLoadsAndStatusCodeIsOk() {
        Assert.assertTrue(nopHomePage.verifyHttpStatusOk("https://demo.nopcommerce.com/"));
    }

    @Then("^Search box should be visible$")
    public void searchBoxShouldBeVisible() {
        Assert.assertTrue(nopHomePage.isSearchBoxVisible());
    }

    @Then("^Register link should be present$")
    public void registerLinkShouldBePresent() {
        Assert.assertTrue(nopHomePage.isRegisterLinkPresent());
    }

    @Then("^Log in link should be present$")
    public void loginLinkShouldBePresent() {
        Assert.assertTrue(nopHomePage.isLoginLinkPresent());
    }

    @Then("^Computers menu item should be present$")
    public void computersMenuItemShouldBePresent() {
        Assert.assertTrue(nopHomePage.isComputersMenuItemPresent());
    }
}
