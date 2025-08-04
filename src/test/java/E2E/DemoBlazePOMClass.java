package E2E;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;


public class DemoBlazePOMClass {
	
	
	static WebDriverWait wait = new WebDriverWait(Util.driver, Duration.ofSeconds(10));
	
    
	
	@FindBy(id = "signin2") private WebElement SignUpButton;
	
	@FindBy(id = "sign-username") private WebElement SignUpUserName;
	@FindBy(id = "sign-password") private WebElement SignUpPassword;
	@FindBy(xpath = "//button[normalize-space()='Sign up']") private WebElement SignUpClick;
	
	@FindBy(id="login2") private WebElement LoginButton;
	
	@FindBy(id="loginusername") private WebElement LoginUserName;
	@FindBy(id="loginpassword") private WebElement LoginPassword;
	@FindBy(xpath = "//button[normalize-space()='Log in']") private WebElement LoginClick;
	
	@FindBy(xpath = "//a[normalize-space()='Add to cart']") private WebElement AddToCartButton;
	
	@FindBy(id="cartur") private WebElement CartButton;
	
	@FindBy(xpath="//button[normalize-space()='Place Order']") private WebElement PlaceOrderButton;
	
	@FindBy(id="name") private WebElement NameFormField;
	@FindBy(id="country") private WebElement CountryFormField;
	@FindBy(id="city") private WebElement CityFormField;
	@FindBy(id="card") private WebElement CreditCardFormField;
	@FindBy(id="month") private WebElement MonthFormField;
	@FindBy(id="year") private WebElement YearFormField;
	@FindBy(xpath = "//button[normalize-space()='Purchase']") private WebElement PurchaseButton;
	
	@FindBy(xpath = "/html/body/div[10]/h2") private WebElement SuccessMessage;
	@FindBy(xpath = "/html/body/div[10]/p") private WebElement SuccessText;
	@FindBy(xpath = "//button[normalize-space()='OK']") private WebElement OKButton;
	
	
		
	public void Registration(String UserName , String Password) {
		
		SignUpButton.click();
		
        wait.until(ExpectedConditions.visibilityOf(SignUpUserName));
		SignUpUserName.sendKeys(UserName);
		SignUpPassword.sendKeys(Password);
		
		SignUpClick.click();
		
		wait.until(ExpectedConditions.alertIsPresent());
		Alert Alt1 = Util.driver.switchTo().alert();
		String AlertMessage = Alt1.getText();
		System.out.println("The Message on Alert is: " + AlertMessage);
		
		Assert.assertEquals(AlertMessage, "Sign up successful.");
			
		Alt1.accept();
				
		Util.driver.switchTo().defaultContent();
		
		
	}
	
	public void Login(String UserName , String Password) {
		
		wait.until(ExpectedConditions.visibilityOf(LoginButton));
		LoginButton.click();
		
		wait.until(ExpectedConditions.visibilityOf(LoginUserName));
		LoginUserName.sendKeys(UserName);
		LoginPassword.sendKeys(Password);
		
		LoginClick.click();
		
	}
	
	/*public void Search() {
		
		WebElement Product = Util.driver.findElement(By.xpath("//*[@id='tbodyid']/div[5]"));
		
		WebElement ProductLink = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//*[@id='tbodyid']/div[5]/div/div/h4/a")));

	    WebElement productCard = wait.until(ExpectedConditions.presenceOfElementLocated(Product));
		wait.until(ExpectedConditions.visibilityOf(Product));
		
		((JavascriptExecutor) Util.driver).executeScript("arguments[0].scrollIntoView(true);", Product);
		
		WebElement productLink = wait.until(ExpectedConditions.elementToBeClickable(ProductLink));
		ProductLink.click();
		
	
	}*/
	
	public void Search() {
		
	    By productCardBy = By.xpath("//*[@id='tbodyid']/div[8]");
	    By productLinkBy = By.xpath("//*[@id='tbodyid']/div[8]/div/div/h4/a");

	    WebElement productCard = wait.until(ExpectedConditions.presenceOfElementLocated(productCardBy));
	    ((JavascriptExecutor) Util.driver).executeScript("arguments[0].scrollIntoView(true);", productCard);

	    WebElement productLink = wait.until(ExpectedConditions.elementToBeClickable(productLinkBy));

	    ((JavascriptExecutor) Util.driver).executeScript("arguments[0].click();", productLink);

	}
	
	public void AddToCart() {
		
		wait.until(ExpectedConditions.visibilityOf(AddToCartButton));
		AddToCartButton.click();
		
		wait.until(ExpectedConditions.alertIsPresent());
		Alert Alt2 = Util.driver.switchTo().alert();
		String AlertMessage = Alt2.getText();
		System.out.println("The Message on Alert is: " + AlertMessage);
		
		Alt2.accept();
		
		Util.driver.switchTo().defaultContent();
	
	}
			
	public void GoToCartOption() {
		
		wait.until(ExpectedConditions.visibilityOf(CartButton));
		CartButton.click();
		
	}
	
	public void PlaceOrder() {
		
		wait.until(ExpectedConditions.visibilityOf(PlaceOrderButton));
		PlaceOrderButton.click();
		
	}
	
	public void PurchaseOrder(String Uname,String Ucountry,String Ucity,String UCard,String Month,String Year) {
		
		wait.until(ExpectedConditions.visibilityOf(NameFormField));
		NameFormField.sendKeys(Uname);
		CountryFormField.sendKeys(Ucountry);
		CityFormField.sendKeys(Ucity);
		CreditCardFormField.sendKeys(UCard);
		MonthFormField.sendKeys(Month);
		YearFormField.sendKeys(Year);
		
		PurchaseButton.click();
		
	}
	
	public void SuccessBlock() {
		
		String SMsg = SuccessMessage.getText();
		System.out.println("The Success Message is: " + SMsg);
		Assert.assertEquals(SMsg, "Thank you for your purchase!");
		
		String SMsgText = SuccessText.getText();
		System.out.println("The Success Text is: " + SMsgText);
		Assert.assertTrue(SMsgText.contains("Piyush Prabha Panda"), "Name not found");
		
		OKButton.click();
		
	}
	

}	


