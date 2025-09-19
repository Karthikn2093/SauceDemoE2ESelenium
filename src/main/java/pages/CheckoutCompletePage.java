package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CheckoutCompletePage extends BasePage {

	@FindBy(className = "complete-header")
	private WebElement completeHeader;

	@FindBy(className = "complete-text")
	private WebElement completeText;

	@FindBy(className = "pony_express")
	private WebElement ponyExpressImage;

	public CheckoutCompletePage(WebDriver driver) {
		super(driver);
		PageFactory.initElements(driver, this);
	}

	public boolean isOrderComplete() {
		waitForElementToBeVisible(completeHeader);
		return completeHeader.isDisplayed();
	}

	public String getCompleteHeaderText() {
		waitForElementToBeVisible(completeHeader);
		return completeHeader.getText();
	}

	public String getCompleteText() {
		return completeText.getText();
	}

	public boolean isPonyExpressImageDisplayed() {
		return ponyExpressImage.isDisplayed();
	}

}
