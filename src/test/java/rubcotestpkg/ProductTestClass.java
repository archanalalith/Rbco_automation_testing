package rubcotestpkg;

import org.testng.annotations.Test;
import com.aventstack.extentreports.Status;
import rubcobasepkg.RubcoBaseclass;
import rubcopagepkg.RubcoLoginpageClass;
import rubcopagepkg.RubcoRegisteration;
import rubcopagepkg.ProductpageClass;

public class ProductTestClass extends RubcoBaseclass {

    RubcoRegisteration rg;
    RubcoLoginpageClass rl;
    ProductpageClass pp;

    @Test
    public void verifyproducttocart() throws Exception {

        test = extent.createTest("Product Add to Cart Validation");

        // Page Objects
        rg = new RubcoRegisteration(driver);
        rl = new RubcoLoginpageClass(driver);
        pp = new ProductpageClass(driver);

        // Step 1: Click Login
        rg.getlogbtn();
        test.log(Status.INFO, "Clicked Login button");

        // Step 2: Credentials
        String email = "archanamuttattil@gmail.com";
        String password = "Iloveanu@123";

        rl.setvalueslogin(email, password);
        test.log(Status.INFO, "Entered Email and Password");

        rl.login_btn();
        Thread.sleep(3000);
        test.log(Status.INFO, "Clicked Login");

        // Step 3: Validate login success (same style as login test)
        String expectedWelcomeText = "HI ARCHANA";
        String actualWelcomeText = rl.vergettext();

        if (actualWelcomeText.equalsIgnoreCase(expectedWelcomeText)) {
            test.log(Status.PASS, "Login successful for: " + email);
            System.out.println("Login passed!");
        } else {
            test.log(Status.FAIL, "Login failed for: " + email);
            String screenshotPath = screenshotMethod(driver, "loginFail_" + email);
            test.addScreenCaptureFromPath(screenshotPath);
            return; // stop test if login fails
        }

        // Step 4: Add product to cart
        pp.buycoconutoil();
        test.log(Status.INFO, "Clicked Coconut Oil -> Add to cart -> Proceed to checkout");

        Thread.sleep(3000);

        // Step 5: Verify product added to cart
        String currentUrl = driver.getCurrentUrl();

        if (currentUrl.contains("checkout")) {
            System.out.println("Product added successfully");
            test.log(Status.PASS, "Product successfully added to cart");
        } else {
            System.out.println("Product add failed");
            test.log(Status.FAIL, "Product NOT added");
            String screenshotPath = screenshotMethod(driver, "productAddFail");
            test.addScreenCaptureFromPath(screenshotPath);
        }
    }
}
