package vanillaScripts;

import org.testng.Assert;
import org.testng.annotations.Test;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import net.datafaker.Faker;

import java.util.List;

import org.openqa.selenium.By;
public class E2E {
	
	@Test
	public void test1() {
		WebDriverManager.chromedriver().setup();
		ChromeOptions options = new ChromeOptions();
		options.addArguments("--disable-password-manager-reauthentication");
		options.addArguments("--disable-save-password-bubble");
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.saucedemo.com/v1/");
		driver.findElement(By.id("user-name")).sendKeys("standard_user");
		driver.findElement(By.id("password")).sendKeys("secret_sauce");
		driver.findElement(By.id("login-button")).click();
		
		List<WebElement> productTitles = driver.findElements(By.className("inventory_item_name"));
		//for(WebElement productTitle:productTitles)
		for (int i = 0; i < productTitles.size(); i++) {
			String title = productTitles.get(i).getText();
			if(title.equalsIgnoreCase("Sauce Labs Onesie")) {
				driver.findElements(By.xpath("//button[text()='ADD TO CART']")).get(i).click();
			}
		}
		
		driver.findElement(By.id("shopping_cart_container")).click();
		
		driver.findElement(By.xpath("//a[text()='CHECKOUT']")).click();
		
		Faker faker = new Faker();
		driver.findElement(By.id("first-name")).sendKeys(faker.name().firstName());
		driver.findElement(By.id("last-name")).sendKeys(faker.name().lastName());
		driver.findElement(By.id("postal-code")).sendKeys(faker.address().zipCode());
		driver.findElement(By.xpath("//div[@class='checkout_buttons']/input")).click();
		
		Assert.assertEquals(driver.findElement(By.className("inventory_item_name")).getText(), "Sauce Labs Onesie");
		driver.findElement(By.xpath("//a[text()='FINISH']")).click();
		
		driver.findElement(By.className("complete-header")).isDisplayed();
		driver.quit();
	}

}
