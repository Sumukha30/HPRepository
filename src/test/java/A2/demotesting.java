package A2;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import A1.PageObjectModel.CheckoutPage;
import A1.PageObjectModel.DisplayGroupSelectionPage;
import A1.PageObjectModel.LandingPage;
import A1.PageObjectModel.LoginPage;
import A1.PageObjectModel.ProductSelectionPage;
import A1.TestComponents.Basetest;

import java.io.IOException;
import java.time.Duration;
import java.util.HashMap;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import io.github.bonigarcia.wdm.WebDriverManager;


public class demotesting extends Basetest {
	//String ProductName="ZARA COAT 3";
	@Test(dataProvider="getData",groups="PurchaseOrder")
	public void StandAloneTest(HashMap <String,String> input ) throws IOException, InterruptedException
	{
		LandingPage LandingPage=new LandingPage(driver);
		Thread.sleep(5000);
		//LandingPage.LoginApplication();	
		LandingPage.loc(input.get("Location"));
		LandingPage.LocationContinue();
		Thread.sleep(5000);
		
		DisplayGroupSelectionPage DisplayGroupSelectionPage=new DisplayGroupSelectionPage(driver);
		DisplayGroupSelectionPage.ClickOnMenuePannel();
		DisplayGroupSelectionPage.DisplayGroupSelection(input.get("DisplayGroup"));
		Thread.sleep(5000);
		
		ProductSelectionPage ProductSelectionPage_Multiple=new ProductSelectionPage(driver);
		//	ProductSelectionPage.ProductSelect(input.get("Product"));
		List<WebElement>  ListOfProduct=ProductSelectionPage_Multiple.getListOfProduct();
		ProductSelectionPage_Multiple.getProductByName(input.get("Product"));
		ProductSelectionPage_Multiple.IncreseProductQty(input.get("Product"));
		ProductSelectionPage_Multiple.DecreaseProductQty(input.get("Product"));
		ProductSelectionPage_Multiple.EnterProductQuantity(input.get("Product"));
		ProductSelectionPage_Multiple.AddToCart(input.get("Product"));
		Thread.sleep(3000);
		ProductSelectionPage_Multiple.ProductCheckout();
		Thread.sleep(5000);
		
	}
	@DataProvider
	public Object[][] getData() throws IOException
	{
		List<HashMap<String,String>> data= getJsonDataToMap(System.getProperty("user.dir")+"//src//test//java//A1//data//PurchaseOrder.json");
		return new Object[][] {{data.get(0)}};
	}
	

}

