package A1.PageObjectModel;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import A1.AbstractComponent.AbstractComponent;

public class ProductSelectionPage extends AbstractComponent {
	WebDriver driver;
	public  ProductSelectionPage(WebDriver driver)
	{
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	//.cust-display-group-template-title  title
	@FindBy (css=".product.cardProduct.noProductImage")
	List<WebElement> ListOfProducts;
	
	By ProductAddtoCart=By.cssSelector(".productAddToCart");
	
	By ProductQtyInput=By.xpath(".//div[@class='productQtyInput ng-star-inserted']/input");
	By ProductQtyPlus=By.cssSelector(".productQtyIncrementBtn");
	By ProductQtyMinus=By.cssSelector(".productQtyDecrementBtn");
	
	By ProductCheckoutBtn=By.cssSelector(".cust-cart-checkout-btn");
	
	//By ProductAddtoCart=By.cssSelector(".productAddToCart");
	
	public void ProductSelect(String Product)
	{
		  List<WebElement> ProductList = ListOfProducts;				 
		  for(int i=0;i<ProductList.size();i++)
	        {
	            String pro=ProductList.get(i).getText();
	            if (pro.contains(Product)){
	            	//driver.findElement(ProductQtyInput).sendKeys("1");
	            	driver.findElement(ProductQtyPlus).click();
	                driver.findElements(ProductAddtoCart).get(i).click();
	                break; 
	            }
	        }
	}
	
	public List<WebElement> getListOfProduct()
	{
		System.out.print("getListofProducts");
		return ListOfProducts;
	}

	public  WebElement getProductByName(String Product)
	{
		WebElement getproduct = getListOfProduct().stream().filter(products -> products.findElement(By.cssSelector(".productName")).getText().equals(Product)).findFirst().orElse(null);

		 return getproduct;
	}
	public void IncreseProductQty(String product)
	{
		WebElement prod = getProductByName(product);
		prod.findElement(ProductQtyPlus).click();
	}
	public void DecreaseProductQty(String product)
	{
		WebElement prod = getProductByName(product);
		prod.findElement(ProductQtyMinus).click();
	}
	public void EnterProductQuantity(String product)
	{
		WebElement prod = getProductByName(product);
		prod.findElement(ProductQtyInput).sendKeys("1");

	}
	public void AddToCart(String product)
	{
		WebElement prod = getProductByName(product);
		prod.findElement(ProductAddtoCart).click();
	}
	public void ProductCheckout()
	{
		//WebElement prod = getProductByName(product);
		driver.findElement(ProductCheckoutBtn).click();
	}
}
