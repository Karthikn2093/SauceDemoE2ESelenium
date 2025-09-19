package pages;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CartPage extends BasePage {

	@FindBy(className = "inventory_item_name")
	private List<WebElement> cartItems;

	@FindBy(xpath = "//a[text()='CHECKOUT']")
	private WebElement checkoutButton;

	@FindBy(xpath = "//a[text()='CONTINUE SHOPPING']")
	private WebElement continueShoppingButton;

	@FindBy(className = "cart_item")
	private List<WebElement> cartItemContainers;

	public CartPage(WebDriver driver) {
		super(driver);
		PageFactory.initElements(driver, this);
	}

	public CheckoutInformationPage proceedToCheckout() {
		clickElement(checkoutButton);
		return new CheckoutInformationPage(driver);
	}

	public InventoryPage continueShopping() {
		clickElement(continueShoppingButton);
		return new InventoryPage(driver);
	}
	
	public boolean isProductInCart(String productName) {
        return cartItems.stream()
                .anyMatch(item -> item.getText().equalsIgnoreCase(productName));
    }
	
	public int getCartItemsCount() {
        return cartItemContainers.size();
    }
	
	public List<String> getCartItemNames() {
        return cartItems.stream()
                .map(WebElement::getText)
                .toList();
    }

}
