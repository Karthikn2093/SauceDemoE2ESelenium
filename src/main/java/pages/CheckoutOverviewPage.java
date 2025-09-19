package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CheckoutOverviewPage extends BasePage {

	@FindBy(className = "inventory_item_name")
	private WebElement productName;

	@FindBy(className = "inventory_item_price")
	private WebElement productPrice;

	@FindBy(xpath = "//a[text()='FINISH']")
	private WebElement finishButton;

	@FindBy(xpath = "//a[text()='CANCEL']")
	private WebElement cancelButton;

	@FindBy(className = "summary_tax_label")
	private WebElement taxAmount;

	@FindBy(className = "summary_total_label")
	private WebElement totalAmount;

	public CheckoutOverviewPage(WebDriver driver) {
		super(driver);
		PageFactory.initElements(driver, this);
	}

	public CheckoutCompletePage finishOrder() {
		clickElement(finishButton);
		return new CheckoutCompletePage(driver);
	}

	public CartPage cancel() {
		clickElement(cancelButton);
		return new CartPage(driver);
	}

	public String getProductName() {
		waitForElementToBeVisible(productName);
		return productName.getText();
	}

	public String getProductPrice() {
		return productPrice.getText();
	}

	public String getTaxAmount() {
		return taxAmount.getText();
	}

	public String getTotalAmount() {
		return totalAmount.getText();
	}

}
