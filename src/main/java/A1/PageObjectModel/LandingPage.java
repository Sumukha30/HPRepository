package A1.PageObjectModel;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import A1.AbstractComponent.AbstractComponent;

public class LandingPage  extends AbstractComponent {
	WebDriver driver;
	public  LandingPage(WebDriver driver)
	{
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(css=".cust-choose-a-store-for-pick-up-main")
	WebElement LocationPopup;
	
	@FindBy(xpath="//div[@class='cust-flex-pickup-location-item']/span")
	WebElement LocationName;
	
	@FindBy(xpath="(//div[@class='cust-flex-pickup-location-item'])[1]")
	WebElement kenya;
	
	@FindBy(xpath = "//span[@class='mat-button-wrapper']")
	WebElement LocationContinue;
	
	@FindBy (css=".cust-pickup-location-flex-container-div")
	List<WebElement> ListOfLocation;
	
	By clickOnBookHere=By.cssSelector(".cust-pickup-location-flex-container-div");
	By locations=By.cssSelector(".cust-pickup-location-flex-container-div");
	By Singlelocation = By.xpath("//div[@class='cust-flex-pickup-location-item']/span");

	public void LocationContinue()
	{
		//WaitForElementToAppear(LocationPopup);
		//kenya.click();
		LocationContinue.click();
	}
	public void loc(String Location)
	{
		  List<WebElement> ListLoc = ListOfLocation;				  //driver.findElements(By.cssSelector("div.products__productName.secondaryDarkerBackgroundColor.ng-binding"));
	        for(int i=0;i<ListLoc.size();i++)
	        {
	            String Loc=ListLoc.get(i).getText();
	            if (Loc.contains(Location)){
	                driver.findElements(locations).get(i).click();
	                break; 
	            }
	        }
	}
	
	public void goTo()
	{
		driver.get("https://qahillerangularwebsite.parafait1.com/sale");
	}
}
