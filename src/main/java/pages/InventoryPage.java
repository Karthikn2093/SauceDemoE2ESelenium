package pages;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class InventoryPage extends BasePage {

	@FindBy(className = "inventory_item_name")
	private List<WebElement> productTitles;

	@FindBy(xpath = "//button[text()='ADD TO CART']")
	private List<WebElement> addToCartButtons;

	@FindBy(id = "shopping_cart_container")
	private WebElement shoppingCart;

	@FindBy(className = "shopping_cart_badge")
	private WebElement cartBadge;

	public InventoryPage(WebDriver driver) {
		super(driver);
		PageFactory.initElements(driver, this);
	}

	public InventoryPage addProductToCart(String productName) {

		for (int i = 0; i < productTitles.size(); i++) {
			String title = productTitles.get(i).getText();
			if (title.equalsIgnoreCase(productName)) {
				clickElement(addToCartButtons.get(i));
				break;
			}
		}

		return this;

	}

	public CartPage goToCart() {
		clickElement(shoppingCart);
		return new CartPage(driver);
	}
	
	public int getCartItemCount() {
		try {
			waitForElementToBeVisible(cartBadge);
			return Integer.parseInt(cartBadge.getText());
		}catch (Exception e) {
			return 0;
		}
	}
	
	public boolean isProductDisplayed(String productName) {
		return productTitles.stream()
				.anyMatch(product -> product.getText().equalsIgnoreCase(productName));
	}

}
