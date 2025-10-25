package A1.PageObjectModel;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import A1.AbstractComponent.AbstractComponent;

public class LoginPage  extends AbstractComponent{
	WebDriver driver;
	public LoginPage(WebDriver driver) {
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy (css=".menu6.link-item.ng-star-inserted")
	WebElement LoginBtn;
	
	@FindBy (css=".cust-login-btn")
	WebElement UserLogin;
	
	By EnterUsername=By.xpath("//input[@placeholder='UserName']");
	By EnterPassword=By.xpath("//input[@placeholder='Password']");
	//By Login=By.cssSelector(".cust-login-btn");
	
	public void ClickOnLoginButton()
	{
		LoginBtn.click();
	}
	
	public void EnterUsername(String Username)
	{
		driver.findElement(EnterUsername).sendKeys(Username);
	}
	public void EnterPassword(String Password)
	{
		driver.findElement(EnterPassword).sendKeys(Password);
	}
	public void LoginUser()
	{
		UserLogin.click();
	}
	
	

}
