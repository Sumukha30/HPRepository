package A1.PageObjectModel;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import A1.AbstractComponent.AbstractComponent;

public class CheckoutPage extends AbstractComponent{
	WebDriver driver;
	public CheckoutPage(WebDriver driver) {
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy (xpath="//mat-action-row/button[@class='mat-focus-indicator cust-checkout-continue-btn mat-raised-button mat-button-base mat-primary']")
	WebElement SummeryContinueBtn1;
	
	By SummeryContinueBtn=By.xpath("//mat-action-row/button[@class='mat-focus-indicator cust-checkout-continue-btn mat-raised-button mat-button-base mat-primary']");
	
	By TermsandConditionCheckbox=By.cssSelector(".termsandconditionscheckbox");
	
	@FindBy (xpath="//mat-card-actions/button")
	WebElement AgreeTermsandConditionBtn;
	
	public void SummeryContinue()
	{
		SummeryContinueBtn1.click();
	}
	public void TermsandConditionCheckbox()
	{
		driver.findElement(TermsandConditionCheckbox).click();
	}
	public void AgreeTermsCondition()
	{
		AgreeTermsandConditionBtn.click();
	}
	//.cust-payment-cards
	@FindBy (css=".cust-payment-cards")
	List <WebElement> ListofPaymentModes;
	
	@FindBy (css=".cust-payment-cards")
	WebElement ClickpaymentButton;
	
	@FindBy (css=".mat-dialog-container.ng-tns-c33-24")
	WebElement visibilityofpopupwarning;
	
	@FindBy (css=".cust-payment-confirmation-yes-button")
	WebElement PaymentWarningPopupContinue;
	
	public List<WebElement> getPaymentOptions()
	{
		//.WaitForElementToAppear(visilityofpaymentbutton);
		return ListofPaymentModes;
	}
	public WebElement SelectPaymentMode(String Payment)
	{
		WebElement selectedpayment= getPaymentOptions().stream().filter(pay -> pay.getText().equals(Payment)).findFirst().orElse(null);
		return selectedpayment;
	}
	public void ClickOnpaymentButton()
	{
		ClickpaymentButton.click();
	}
	
	public void PaymentWarningPopUp()
	{
		try {
		    // Check if the element is displayed
		    if (visibilityofpopupwarning.isDisplayed()) {
		        // Click the continue button on the warning popup
		        PaymentWarningPopupContinue.click();
		    }
		} catch (NoSuchElementException | StaleElementReferenceException e) 
		
		{
		    // Handle the case when the element is not found or is stale
		    // You can log the exception or simply proceed to the next step
		    System.out.println("Warning popup not displayed, proceeding to next step.");
		}
	}
}
