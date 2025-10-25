package A1.PageObjectModel;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import A1.AbstractComponent.AbstractComponent;

public class DisplayGroupSelectionPage extends AbstractComponent {
	WebDriver driver;
	public  DisplayGroupSelectionPage(WebDriver driver)
	{
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	//.cust-display-group-template-title  title
	@FindBy (css=".cust-display-group-template-mat-card2")
	List<WebElement> ListOfDisplayGroups;
	
	By DisplayGroup_ViewProduct_btn=By.cssSelector(".cust-display-group-template-btn");
	
	@FindBy (css=".menu3.link-item.ng-star-inserted")
	WebElement MenuePannelSelection;
	
	public void ClickOnMenuePannel()
	{
		MenuePannelSelection.click();
	}
	public void DisplayGroupSelection(String DisplayGroup)
	{
		  List<WebElement> DisplayGroups = ListOfDisplayGroups;				 
		  for(int i=0;i<DisplayGroups.size();i++)
	        {
	            String Loc=DisplayGroups.get(i).getText();
	            if (Loc.contains(DisplayGroup)){
	                driver.findElements(DisplayGroup_ViewProduct_btn).get(i).click();
	                break; 
	            }
	        }
	}
}
