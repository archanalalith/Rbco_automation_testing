package rubcotestpkg;

import org.testng.annotations.Test;

import rubcobasepkg.RubcoBaseclass;
import rubcopagepkg.RubcoRegisteration;

public class RubcoRegisterTest  extends RubcoBaseclass{
	RubcoRegisteration rg;
	@Test
	public void verifyregistration() {
		rg= new RubcoRegisteration(driver);
		rg.getlogbtn();
		rg.getregbtn();
		rg.setValueReg("firstname", "lastname", "username", "email", "password");
		rg.getregistration();
	}

}
