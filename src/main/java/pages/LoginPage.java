package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage extends BasePage {

	@FindBy(id = "user-name")
	private WebElement userNameField;

	@FindBy(id = "password")
	private WebElement passwordField;

	@FindBy(id = "login-button")
	private WebElement loginButton;

	public LoginPage(WebDriver driver) {
		super(driver);
		PageFactory.initElements(driver, this);
	}

	public InventoryPage login(String username, String password) {
		enterText(userNameField, username);
		enterText(passwordField, password);
		clickElement(loginButton);
		return new InventoryPage(driver);
	}

	public boolean isLoginPageDisplayed() {
		return userNameField.isDisplayed() && passwordField.isDisplayed();
	}

}
