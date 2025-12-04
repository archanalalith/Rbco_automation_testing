package rubcotestpkg;


import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;

import rubcobasepkg.RubcoBaseclass;
import rubcopagepkg.RubcoLoginpageClass;
import rubcopagepkg.RubcoRegisteration;

public class RubcoLoginpageTestClass extends RubcoBaseclass{
	RubcoLoginpageClass rl;
	RubcoRegisteration rg;
	@Test
	
	
	public void verifylogin() {
	rg= new RubcoRegisteration(driver);	
	rl= new RubcoLoginpageClass(driver);
	rg.getlogbtn();
	rl.setvalueslogin("email", "password");
	rl.login_btn();
	
	
	}
	

}
