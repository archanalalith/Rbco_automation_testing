//package rubcotestpkg;
//
//import org.testng.annotations.Test;
//
//import rubcobasepkg.RubcoBaseclass;
//import rubcopagepkg.ProductpageClass;
//import rubcopagepkg.RubcoBilling;
//import rubcopagepkg.RubcoLoginpageClass;
//import rubcopagepkg.RubcoRegisteration;
//
//public class RbcoBillingTestClass extends RubcoBaseclass {
//	
//	 RubcoRegisteration rg;
//		RubcoLoginpageClass rl;
//		 ProductpageClass pp;
//		 RubcoBilling rb;
//		 @Test
//		 public void verifyproductTOcart() throws InterruptedException {
//			 
//			 rg= new RubcoRegisteration(driver);	
//			 rl=new RubcoLoginpageClass(driver);
//			 pp= new ProductpageClass(driver);
//			 rb=new RubcoBilling (driver);
//			 rg.getlogbtn();
//				rl.setvalueslogin("archanamuttattil@gmail.com", "Iloveanu@123S");
//				rl.login_btn();
//				pp.buycoconutoil();
//				
//				rb.setbillingdetalies("firstnameb", "lastnameb", "addressb", "billingcity", "postcodeb", "phoneb", "emailb");
//				rb.getplaceorder();			      
//}
//}


package rubcotestpkg;

import org.testng.annotations.Test;

import rubcobasepkg.RubcoBaseclass;
import rubcopagepkg.ProductpageClass;
import rubcopagepkg.RubcoBilling;
import rubcopagepkg.RubcoLoginpageClass;
import rubcopagepkg.RubcoRegisteration;
import com.aventstack.extentreports.Status;

public class RbcoBillingTestClass extends RubcoBaseclass {

	RubcoRegisteration rg;
	RubcoLoginpageClass rl;
	ProductpageClass pp;
	RubcoBilling rb;

	@Test
	public void verifyBillingFlow() throws Exception {

		test = extent.createTest("Billing Page - Wishlist & Buy Product Validation");

		rg = new RubcoRegisteration(driver);
		rl = new RubcoLoginpageClass(driver);
		pp = new ProductpageClass(driver);
		rb = new RubcoBilling(driver);

		
		rg.getlogbtn();
		rl.setvalueslogin("archanamuttattil@gmail.com", "Iloveanu@123");
		rl.login_btn();

		
		//rb.verifyWishlistFlow();

		// 2. Product buy flow
		pp.buycoconutoil(); 
		//rb.verifyBuySingleProduct();
		rb.fillBillingDetails();
		rb.clickPlaceOrder();

		test.log(Status.INFO, "Billing flow test completed");
	}
}
