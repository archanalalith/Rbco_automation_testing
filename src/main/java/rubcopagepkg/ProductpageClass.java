package rubcopagepkg;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ProductpageClass {
	WebDriver driver;
	@FindBy(xpath = "//img[@alt='Rubco virgin coconut oil']")WebElement coconutoil;
	@FindBy(xpath = "//a[@aria-label='Add to cart: “Rubco Nutri-ko 175ml”']")WebElement prdselect;
	@FindBy(xpath ="//a[@class='flex align-items-center mlft20 openMiniCart']//*[name()='svg']")WebElement addcarticon;
	@FindBy(xpath = "//a[normalize-space()='Proceed to checkout']")WebElement proceedcheckout;
	
	
	public ProductpageClass(WebDriver driver) {
		// TODO Auto-generated constructor stub
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	

	public void buycoconutoil() throws InterruptedException {
		// TODO Auto-generated method stub
		
		coconutoil.click();
		Thread.sleep(1000);
		prdselect.click();
		Thread.sleep(2000);
		addcarticon.click();
		Thread.sleep(1000);
		proceedcheckout.click();
		Thread.sleep(1000);
	}

	

}
