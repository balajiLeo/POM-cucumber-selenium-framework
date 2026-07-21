package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.CacheLookup;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.WebDriverWait;

import utils.BaseDriverClass;
import definitions.Hooks;

// https://www.saucedemo.com/
public class LoginPage extends BaseDriverClass {

	@FindBy(xpath = "//input[@id='user-name']")
	@CacheLookup
	private WebElement usernameTextField;

	@FindBy(xpath = "//input[@id='password']")
	@CacheLookup
	private WebElement passwordTextField;

	@FindBy(xpath = "//input[@id='login-button']")
	@CacheLookup
	private WebElement loginButton;

	public LoginPage(WebDriver driver, WebDriverWait wait) {
		super(driver, wait);
		PageFactory.initElements(driver, this);
	}

	public static LoginPage createFromHooks() throws Exception {
		return new LoginPage(definitions.Hooks.driver, new org.openqa.selenium.support.ui.WebDriverWait(definitions.Hooks.driver, 5));
	}

	public void loginToSite(String username, String password) {
		waitUntilElementVisible(usernameTextField);
		usernameTextField.sendKeys(username);
		passwordTextField.sendKeys(password);
		loginButton.click();
	}

	public Boolean verifyOnLoginPage() {
		waitUntilElementVisible(usernameTextField);
		return usernameTextField.isDisplayed();
	}

	// --- Additions for TC-LOGIN-P01 ---
	public boolean isUsernameFieldVisible() {
		waitUntilElementVisible(usernameTextField);
		return usernameTextField.isDisplayed();
	}

	public boolean isUsernameFieldEnabled() {
		waitUntilElementVisible(usernameTextField);
		return usernameTextField.isEnabled();
	}

	public boolean isUsernameFieldReadOnly() {
		waitUntilElementVisible(usernameTextField);
		String readonly = usernameTextField.getAttribute("readonly");
		return readonly != null && (readonly.equals("true") || readonly.equals("readonly"));
	}

	public boolean isPasswordFieldVisible() {
		waitUntilElementVisible(passwordTextField);
		return passwordTextField.isDisplayed();
	}

	public boolean isPasswordFieldEnabled() {
		waitUntilElementVisible(passwordTextField);
		return passwordTextField.isEnabled();
	}

	public boolean isPasswordFieldReadOnly() {
		waitUntilElementVisible(passwordTextField);
		String readonly = passwordTextField.getAttribute("readonly");
		return readonly != null && (readonly.equals("true") || readonly.equals("readonly"));
	}

	public boolean isLoginButtonVisible() {
		waitUntilElementVisible(loginButton);
		return loginButton.isDisplayed();
	}

	public boolean isLoginButtonEnabled() {
		waitUntilElementVisible(loginButton);
		return loginButton.isEnabled();
	}
}
