package rubcotestpkg;

import org.testng.annotations.Test;
import com.aventstack.extentreports.Status;
import rubcobasepkg.RubcoBaseclass;
import rubcopagepkg.RubcoHomePageClass;

public class RubcoHomePageTestClass extends RubcoBaseclass {

    @Test
    public void verifyHomepage() throws Exception {

        test = extent.createTest("Home Page Full Validation");

        RubcoHomePageClass hp = new RubcoHomePageClass(driver);

        // 1) Title
        hp.checkTitle();

        // 2) Logo
        hp.checkLogo();
        
        
       // hp.checkClickableAndNavigation(hp.homeicon, "rubcogroup.com", "Home") ;
        hp.checkClickableAndNavigation(hp.shopicon, "shop", "Shop");
        hp.checkClickableAndNavigation(hp.aboutusicon, "about-us", "About Us");
        hp.checkClickableAndNavigation(hp.ourstoreicon, "stores", "Our Stores");
        hp.checkClickableAndNavigation(hp.contanctusicon, "contact", "Contact Us");

        test.log(Status.INFO, "Home Page Validation Completed");
    }
}

