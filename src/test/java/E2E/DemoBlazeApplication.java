package E2E;

import java.io.IOException;

import org.openqa.selenium.support.PageFactory;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
public class DemoBlazeApplication {
	
	static DemoBlazePOMClass DBPOM;
	ExtentReports report;
    ExtentTest test;
	
	
  @Test(priority = 1)
  public void RegistrationFunctionality() throws IOException {
	  
	  test = report.createTest("Registration Test Case");
	  DBPOM.Registration("Prabha1","Piyush123Piyush");
	  test.info("Registration Done");
	  test.addScreenCaptureFromPath(Util.captureScreenshot("Registration_Successful"));
	  
  }
  @Test(priority = 2)
  public void LoginFunctionality() {
	  
	  test = report.createTest("Login Test Case");
	  DBPOM.Login("Prabha1", "Piyush123Piyush");
	  test.info("Login Done");
	  test.addScreenCaptureFromPath(Util.captureScreenshot("Login_Successful"));
	 
  }
  @Test(priority = 3)
  public void SearchProduct() {
	  
	  test = report.createTest("Search Product Test Case");
	  DBPOM.Search();
	  test.info("Search Done");
	  test.addScreenCaptureFromPath(Util.captureScreenshot("ProductSearch_Successful"));
	  
  } 
  @Test(priority = 4)
  public void AddToCartProduct() {
	  
	  test = report.createTest("Add Product to Cart Test Case");
	  DBPOM.AddToCart();
	  test.info("Added to Cart");
	  test.addScreenCaptureFromPath(Util.captureScreenshot("ProductAdded_Successful"));
	  
  }
  @Test(priority = 5)
  public void GoToCart() {
	  
	  test = report.createTest("Go To Cart Test Case");
	  DBPOM.GoToCartOption();
	  test.info("Go To Cart");
	  test.addScreenCaptureFromPath(Util.captureScreenshot("CartUpdate_Successful"));
	  
  }
  @Test(priority = 6)
  public void PlaceOrder() {
	  
	  test = report.createTest("Place Order Test Case");
	  DBPOM.PlaceOrder();
	  test.info("Order Placed");
	  test.addScreenCaptureFromPath(Util.captureScreenshot("OrderPlaced_Successful"));
	  
  } 
  @Test(priority = 7)
  public void PurchaseProduct() {
	  
	  test = report.createTest("Check Out Test Case");
	  DBPOM.PurchaseOrder("Piyush Prabha Panda","India","Bangalore","1212121","July","2025");
	  test.info("Success Message");
	  test.addScreenCaptureFromPath(Util.captureScreenshot("ProductPurchase_Successful"));
	  
  }
  @Test(priority = 8)
  public void SuccessBlock() {
	  
	  test = report.createTest("Product Purchased Successfully Test Case");
	  DBPOM.SuccessBlock();
	  test.info("Back to Home Page");
	  test.addScreenCaptureFromPath(Util.captureScreenshot("Back_To_Home_Page"));
  }
  @BeforeTest
  public void beforeTest() {
	  
	  Util.LaunchBrowser();
	  DBPOM = PageFactory.initElements(Util.driver,DemoBlazePOMClass.class);
	  report = Util.ExtentReport();
  }

  @AfterTest
  public void afterTest() {
	  report.flush();
	  Util.QuitBrowser();
  }

}
