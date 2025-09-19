package testData;
import org.testng.annotations.DataProvider;

public class DataProviders {
	
	@DataProvider(name = "loginData")
	public Object[][] getLoginData() {
		return new Object[][] {
			{TestData.STANDARD_USER, TestData.PASSWORD, true}
		};
	}
	
	@DataProvider(name = "productData")
	public Object[][] getProductData(){
		return new Object[][] {
			{TestData.SAUCE_LABS_ONESIE},
            {TestData.SAUCE_LABS_BACKPACK},
            {TestData.SAUCE_LABS_BIKE_LIGHT}
		};
	}
	
	 @DataProvider(name = "checkoutData")
	    public Object[][] getCheckoutData() {
	        return new Object[][] {
	            {"John", "Doe", "12345"},
	            {"Jane", "Smith", "54321"},
	            {"Bob", "Johnson", "67890"}
	        };
	    }

}
