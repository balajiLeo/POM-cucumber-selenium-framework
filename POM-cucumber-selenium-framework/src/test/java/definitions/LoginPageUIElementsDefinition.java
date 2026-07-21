package definitions;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import org.junit.Assert;
import pages.LoginPage;

public class LoginPageUIElementsDefinition {
    private LoginPage loginPage;

    public LoginPageUIElementsDefinition() throws Exception {
        loginPage = LoginPage.createFromHooks();
    }

    @Given("^User is on the SauceDemo login page$")
    public void userIsOnLoginPage() {
        Assert.assertTrue("Login page did not load correctly.", loginPage.verifyOnLoginPage());
    }

    @Then("^Username input field should be visible and enabled$")
    public void usernameInputFieldVisibleAndEnabled() {
        Assert.assertTrue("Username input field is not visible.", loginPage.isUsernameFieldVisible());
        Assert.assertTrue("Username input field is not enabled.", loginPage.isUsernameFieldEnabled());
        Assert.assertFalse("Username input field should not be readonly.", loginPage.isUsernameFieldReadOnly());
    }

    @Then("^Password input field should be visible and enabled$")
    public void passwordInputFieldVisibleAndEnabled() {
        Assert.assertTrue("Password input field is not visible.", loginPage.isPasswordFieldVisible());
        Assert.assertTrue("Password input field is not enabled.", loginPage.isPasswordFieldEnabled());
        Assert.assertFalse("Password input field should not be readonly.", loginPage.isPasswordFieldReadOnly());
    }

    @Then("^Login button should be visible and enabled$")
    public void loginButtonVisibleAndEnabled() {
        Assert.assertTrue("Login button is not visible.", loginPage.isLoginButtonVisible());
        Assert.assertTrue("Login button is not enabled.", loginPage.isLoginButtonEnabled());
    }
}
