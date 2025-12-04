package rubcopagepkg;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class RubcoRegisteration {
	WebDriver driver ;
	@FindBy(xpath  ="//a[@class='NoLogged loginpop']")WebElement loginicon;
	@FindBy(xpath = "//a[@class='Common-button mtop30']")WebElement registericon;
	@FindBy(id  = "reg_billing_first_name")WebElement fname;
	@FindBy(id = "reg_billing_last_name")WebElement lname;
	@FindBy(id = "reg_username")WebElement uname;
	@FindBy(id = "reg_email")WebElement eml;
	@FindBy(id = "reg_password")WebElement pwd;
	@FindBy(xpath = "//button[normalize-space()='Register']")WebElement reg;
	
	
	
	public RubcoRegisteration(WebDriver driver) {
		// TODO Auto-generated constructor stub
		PageFactory.initElements(driver, this);
	}

	public void getlogbtn() {
		loginicon.click();
	}
	
	public void getregbtn() {
		registericon.click();
	}
	
	
	public void setValueReg(String firstname, String lastname, String username, String email, String password) {
	    fname.clear();
	    fname.sendKeys(firstname);

	    lname.clear();
	    lname.sendKeys(lastname);

	    uname.clear();
	    uname.sendKeys(username);

	    eml.clear();
	    eml.sendKeys(email);

	    pwd.clear();
	    pwd.sendKeys(password);
	}

	/*public void setValueReg(String firstname,String lastname,String username ,String email,String password) {
		fname.sendKeys("archana");
		lname.sendKeys("akash");
		uname.sendKeys("archananu");
		eml.sendKeys("archanamuttattil@gmail.com");
		pwd.sendKeys("Iloveanu@123");
	}*/
	public void getregistration() {
		reg.click();
	}
}

