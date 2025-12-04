package rubcotestpkg;

import org.testng.annotations.Test;

import rubcobasepkg.RubcoBaseclass;
import rubcopagepkg.BrokenlinkClass;
import com.aventstack.extentreports.Status;


public class BrokenlinkTestClass extends RubcoBaseclass {

    @Test
    public void verifyBrokenLinks() throws Exception {

        test = extent.createTest("Broken Link Validation Test");

        BrokenlinkClass bl = new BrokenlinkClass(driver);

        bl.checkBrokenLinks(); // run checker

        test.log(Status.INFO, "Broken link check completed.");
    }
}

