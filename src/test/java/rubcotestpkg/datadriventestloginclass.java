package rubcotestpkg;

import java.io.IOException;

import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;

import com.aventstack.extentreports.Status;


import rubcobasepkg.RubcoBaseclass;
import rubcopagepkg.RubcoExelutlites;
import rubcopagepkg.RubcoLoginpageClass;
import rubcopagepkg.RubcoRegisteration;


public class datadriventestloginclass extends  RubcoBaseclass{
	@Test
	public void verifyValues() throws InterruptedException, IOException {
		test=extent.createTest("login validation");
		RubcoLoginpageClass log = new RubcoLoginpageClass(driver);
		RubcoRegisteration rg= new RubcoRegisteration(driver);	
		String xl="C:\\Users\\USER\\Downloads\\RUBCOLOGIN SHEET.xlsx";
		String Sheet="Sheet1";
		int rowCount=RubcoExelutlites.getRowCount(xl, Sheet);
		System.out.println(rowCount);

		
		for(int i=1;i<rowCount;i++) {
			rg.getlogbtn();
				String email =RubcoExelutlites.getCellValue(xl, Sheet, i, 0);
				System.out.println("email: "+ email);

				String password=RubcoExelutlites.getCellValue(xl, Sheet, i, 1);
				System.out.println("password: "+password);
				String exp= RubcoExelutlites.getCellValue(xl, Sheet, i, 2);
				log.setvalueslogin(email, password);
				Thread.sleep(2000);
				log.login_btn();
			
					if(exp.equalsIgnoreCase("pass")) {
						String ver=log.vergettext();
						System.out.println(ver);
						String act_ver="HI ARCHANA";
						if(ver.equalsIgnoreCase(act_ver)) {
						System.out.println("login passed");
						   test.log(Status.PASS, "Login successful for user: " + email);
				            //Thread.sleep(1000);
				            log.loginout();
				        } else {
				            System.out.println("Login should have failed but passed");
				            test.log(Status.FAIL, "Unexpected pass for user: " + email);
				            String screenshotPath = screenshotMethod(driver, "login_fail_" + email);
				            test.addScreenCaptureFromPath(screenshotPath);
				        }
				        Thread.sleep(1000);
				        driver.get(url);
				        //log.loginout(); 
				    }
				else {
				      //  WebElement msg = log.error_msg();
					String act_url=driver.getCurrentUrl();
					String exp_url="https://www.rubcogroup.com/";
				        if ( exp.equalsIgnoreCase("fail")) {
				        	if(act_url.equals(exp_url)) {
				            System.out.println("Login failed as expected");
				            test.log(Status.PASS, "Login failed correctly for user: " + email);
				           
				        } else {
				            System.out.println("Login failed unexpectedly");
				            test.log(Status.FAIL, "Unexpected failure for user: " + email);
				            String screenshotPath = screenshotMethod(driver, "login_fail_" + email);
				            test.addScreenCaptureFromPath(screenshotPath);
				        }
				        
					}
				}


			}


		}
	

}

