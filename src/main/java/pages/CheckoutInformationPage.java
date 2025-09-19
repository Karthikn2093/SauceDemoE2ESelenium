package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CheckoutInformationPage extends BasePage{
	
	@FindBy(id = "first-name")
	private WebElement firstNameField;
	
	@FindBy(id = "last-name")
    private WebElement lastNameField;
    
    @FindBy(id = "postal-code")
    private WebElement postalCodeField;
    
    @FindBy(xpath = "//div[@class='checkout_buttons']/input")
    private WebElement continueButton;
    
    @FindBy(xpath = "//a[text()='CANCEL']")
    private WebElement cancelButton;
	
	public CheckoutInformationPage(WebDriver driver) {
		super(driver);
		PageFactory.initElements(driver, this);
	}
	
	 public CheckoutOverviewPage fillInformationAndContinue(String firstName, String lastName, String postalCode) {
	        enterText(firstNameField, firstName);
	        enterText(lastNameField, lastName);
	        enterText(postalCodeField, postalCode);
	        clickElement(continueButton);
	        return new CheckoutOverviewPage(driver);
	    }
	 
	 public CartPage cancel() {
	        clickElement(cancelButton);
	        return new CartPage(driver);
	    }
	    
	    public boolean isCheckoutInformationPageDisplayed() {
	        return firstNameField.isDisplayed() && 
	               lastNameField.isDisplayed() && 
	               postalCodeField.isDisplayed();
	    }

}
