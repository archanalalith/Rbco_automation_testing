package rubcopagepkg;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.aventstack.extentreports.Status;

import rubcobasepkg.RubcoBaseclass;

public class RubcoBilling {
	
	WebDriver driver;
	@FindBy(xpath = "//img[@alt='Rubco furniture']")WebElement frunitureimg;
	@FindBy(xpath = "(//*[name()='svg'][@id='yith-wcwl-icon-heart-outline'])[2]")
	WebElement fruniture1wishlist;
	@FindBy(xpath = "//img[@alt='Rubco footwear']")WebElement footwareimage;
	@FindBy(xpath = "(//*[name()='svg'][@id='yith-wcwl-icon-heart-outline'])[2]")
	WebElement footwarewishlist;
    @FindBy(xpath = "//section[@class='SecondSection Com40 com60 lightBG']//div[2]//a[1]")WebElement mattressicon;
    @FindBy(xpath = "//a[@aria-label='Select options for “Rubco Sappire Mattress”']") WebElement selectmattress;
    @FindBy(xpath ="//div[@class='yith-wcwl-add-to-wishlist add-to-wishlist-912 yith-wcwl-add-to-wishlist--link-style yith-wcwl-add-to-wishlist--single wishlist-fragment on-first-load']//span[contains(text(),'Add to wishlist')]")
    WebElement mattresswishlist;
	@FindBy(xpath = "//input[@id='billing_first_name']")WebElement ftname;
	@FindBy(xpath = "//input[@id='billing_last_name']")WebElement ltname;
	@FindBy(xpath = "//input[@id='billing_address_1']") WebElement billaddress;
	@FindBy(xpath = "//input[@id='billing_city']")WebElement billcity;
	@FindBy(xpath = "//input[@id='billing_postcode']")WebElement post;
	@FindBy(xpath = "//input[@id='billing_phone']")WebElement billphn;
	@FindBy(xpath = "//input[@id='billing_email']")WebElement billemail;
	@FindBy(xpath = "//button[@id='place_order']")WebElement placeorderbtn;
	
	
	
	public RubcoBilling(WebDriver driver) {
		// TODO Auto-generated constructor stub
		this.driver = driver;

		PageFactory.initElements(driver, this);
	}

//	// ******************** WISHLIST VERIFICATION *************************
//		public void verifyWishlistFlow() throws Exception {
//
//			RubcoBaseclass.test.log(Status.INFO, "Checking Wishlist for Furniture");
//
//			frunitureimg.click();
//			Thread.sleep(1000);
//
//			fruniture1wishlist.click();
//			Thread.sleep(1000);
//
//			RubcoBaseclass.test.log(Status.PASS, "Furniture added to wishlist successfully");
//
//			driver.navigate().back();
//			Thread.sleep(1500);
//
//			RubcoBaseclass.test.log(Status.INFO, "Checking Wishlist for Footwear");
//
//			footwareimage.click();
//			Thread.sleep(1000);
//
//			footwarewishlist.click();
//			Thread.sleep(1000);
//
//			RubcoBaseclass.test.log(Status.PASS, "Footwear added to wishlist successfully");
//
//			driver.navigate().back();
//			Thread.sleep(1500);
//		}

		
		public void fillBillingDetails() throws Exception {
			try {
		ftname.clear();
		ftname.sendKeys("ravana");
		
		ltname.clear();
		ltname.sendKeys("raja");
		
		billaddress.clear();
		billaddress.sendKeys("rajkotta,near dhanushkodi,srilanka");
		
		billcity.clear();
		billcity.sendKeys("srilanka");
		
		post.clear();
		post.sendKeys("695100");
		
		billphn.clear();
		billphn.sendKeys("9694707031");
		
		billemail.clear();
		billemail.sendKeys("ravanaraj@gmail.com");
		
		RubcoBaseclass.test.log(Status.PASS, "Billing details entered successfully");
			} catch (Exception e) {
				RubcoBaseclass.test.log(Status.FAIL, "billing detalies entered failed");
				String shot = RubcoBaseclass.screenshotMethod(driver, "billing_detalies_fail");
				RubcoBaseclass.test.addScreenCaptureFromPath(shot);
				
			}
	}
		public void clickPlaceOrder() throws Exception {

			try {
				placeorderbtn.click();
				RubcoBaseclass.test.log(Status.PASS, "Clicked Place Order Button");
			} catch (Exception e) {
				RubcoBaseclass.test.log(Status.FAIL, "Place Order failed");
				String shot = RubcoBaseclass.screenshotMethod(driver, "placeorder_fail");
				RubcoBaseclass.test.addScreenCaptureFromPath(shot);
			}
		}
	}

