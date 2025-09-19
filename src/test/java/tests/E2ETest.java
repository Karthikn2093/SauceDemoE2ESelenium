package tests;

import org.testng.Assert;

import org.testng.annotations.Test;

import net.datafaker.Faker;
import pages.*;
import testData.TestData;

public class E2ETest extends BaseTest{
	
	
	private Faker faker;
	
	
	@Test
	public void completeE2ECheckoutFlow() {
		// Navigate to application
		driver.get(TestData.BASE_URL);
		// Initialize Login Page and login
		LoginPage loginPage = new LoginPage(driver);
		Assert.assertTrue(loginPage.isLoginPageDisplayed(), "Login page is not displayed");
		InventoryPage inventoryPage = loginPage.login(TestData.STANDARD_USER, TestData.PASSWORD);

		// Verify product is available and add to cart
		Assert.assertTrue(inventoryPage.isProductDisplayed(TestData.SAUCE_LABS_ONESIE),
				"Product " + TestData.SAUCE_LABS_ONESIE + " is not displayed");
		inventoryPage.addProductToCart(TestData.SAUCE_LABS_ONESIE);

		// Verify item was added to cart
		Assert.assertEquals(inventoryPage.getCartItemCount(), 1, "Cart should contain 1 item after adding product");

		// Go To Cart
		CartPage cartPage = inventoryPage.goToCart();
		Assert.assertTrue(cartPage.isProductInCart(TestData.SAUCE_LABS_ONESIE), "Product is not found in cart");
		Assert.assertEquals(cartPage.getCartItemsCount(), 1, "Cart should contain exactly 1 item");

		// Proceed to checkout
		CheckoutInformationPage checkoutInfoPage = cartPage.proceedToCheckout();
		Assert.assertTrue(checkoutInfoPage.isCheckoutInformationPageDisplayed(),
				"Checkout information page is not displayed");
		faker = new Faker();
		// Fill checkout information
		CheckoutOverviewPage checkoutOverviewPage = checkoutInfoPage.fillInformationAndContinue(faker.name().firstName(),
				faker.name().lastName(), faker.address().zipCode());

		// Verify product in overview
		Assert.assertEquals(checkoutOverviewPage.getProductName(), TestData.SAUCE_LABS_ONESIE,
				"Product in checkout overview doesn't match expected");

		// Complete order
		CheckoutCompletePage completePage = checkoutOverviewPage.finishOrder();

		Assert.assertTrue(completePage.isOrderComplete(), "Order completion page is not displayed");
		Assert.assertEquals(completePage.getCompleteHeaderText(), TestData.SUCCESS_MESSAGE,
				"Success message doesn't match expected text");
		Assert.assertTrue(completePage.isPonyExpressImageDisplayed(),
				"Pony express image should be displayed on completion page");

	}

}
