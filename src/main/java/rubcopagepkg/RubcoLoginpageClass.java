package rubcopagepkg;


import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;


public class RubcoLoginpageClass {
	WebDriver driver;
	@FindBy(xpath = "//input[@id='username']")WebElement usname;
	@FindBy(xpath = "//input[@id='password']")WebElement pswrd;
	@FindBy(xpath = "//button[normalize-space()='Login']")WebElement loggbtn;
	@FindBy(xpath = "//a[normalize-space()='Hi archana']")WebElement verifiedlogin;
	@FindBy(xpath = "//a[@class='NoLogged loginpop']")WebElement nonverifiedlogin;
	@FindBy(xpath = "//li[contains(text(),'The login information you have entered is incorrect')]")WebElement error;
	@FindBy(xpath = "//li[@id='menu-item-93']//a[contains(text(),'Logout')]")WebElement logoutbtn;
	
	
	
	
	public RubcoLoginpageClass(WebDriver driver) {
		// TODO Auto-generated constructor stub
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	public void setvalueslogin(String email,String password)
	{
		usname.sendKeys(email);
		
		pswrd.sendKeys(password);

	}
	public void login_btn()
	{
		loggbtn.click();
	}
	public void loginout() throws InterruptedException {
		Actions act =new Actions(driver);	
	 act.moveToElement(verifiedlogin).perform();
     	Thread.sleep(2000);
		logoutbtn.click();
	}

	public  String vergettext() {
		String ver=verifiedlogin.getText();
	
		return ver;
		
		
	}
	public String nongettext() {
		String nonver=nonverifiedlogin.getText();
		return nonver;
	}

	public WebElement error_msg() {
		// TODO Auto-generated method stub
		
		return error;
	}

}
