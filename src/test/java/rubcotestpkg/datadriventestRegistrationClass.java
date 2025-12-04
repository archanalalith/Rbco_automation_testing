package rubcotestpkg;

import java.io.IOException;

import org.testng.annotations.Test;

import com.aventstack.extentreports.Status;

import rubcobasepkg.RubcoBaseclass;
import rubcopagepkg.RubcoExelutlites;
import rubcopagepkg.RubcoRegisteration;

public class datadriventestRegistrationClass extends RubcoBaseclass {

    @Test
    public void verifyRegistrationDDT() throws IOException, InterruptedException {

        test = extent.createTest("Registration Data-Driven Test");

        RubcoRegisteration reg = new RubcoRegisteration(driver);

        String xl = "C:\\Users\\USER\\Downloads\\rubco_registration_data_sheet (1).xlsx";
        String sheet = "Sheet1";

        int rowCount = RubcoExelutlites.getRowCount(xl, sheet);
        System.out.println("Total rows: " + rowCount);

        for (int i = 1; i <= rowCount; i++) {

            reg.getlogbtn();
            reg.getregbtn();

            String firstname = RubcoExelutlites.getCellValue(xl, sheet, i, 0);
            String lastname = RubcoExelutlites.getCellValue(xl, sheet, i, 1);
            String username = RubcoExelutlites.getCellValue(xl, sheet, i, 2);
            String email = RubcoExelutlites.getCellValue(xl, sheet, i, 3);
            String password = RubcoExelutlites.getCellValue(xl, sheet, i, 4);
            String expected = RubcoExelutlites.getCellValue(xl, sheet, i, 5);

            System.out.println("Row: " + i);
            System.out.println("FName: " + firstname);
            System.out.println("Email: " + email);
            System.out.println("expec value= "+ expected);

            reg.setValueReg(firstname, lastname, username, email, password);
            reg.getregistration();
            Thread.sleep(2000);

            String actualUrl = driver.getCurrentUrl();
            String expectedSuccessUrl = "https://www.rubcogroup.com/my-account/";

            if (expected.equalsIgnoreCase("pass")) {

                if (actualUrl.contains("my-account")) {
                    System.out.println("Registration Successful for: " + email);
                    test.log(Status.PASS, "Registration success for: " + email);
                } else {
                    System.out.println("Registration expected to pass but failed");
                    test.log(Status.FAIL, "Unexpected FAIL for: " + email);

                    String shot = screenshotMethod(driver, "reg_fail_" + email);
                    test.addScreenCaptureFromPath(shot);
                }
                driver.get(url);

            } else if (expected.equalsIgnoreCase("fail")) {

                if (!actualUrl.contains("my-account")) {
                    System.out.println("Registration failed as expected for: " + email);
                    test.log(Status.PASS, "Correct FAIL for: " + email);
                } else {
                    System.out.println("Registration passed unexpectedly");
                    test.log(Status.FAIL, "Unexpected PASS for: " + email);

                    String shot = screenshotMethod(driver, "reg_unexpected_pass_" + email);
                    test.addScreenCaptureFromPath(shot);
                }
            }

            // Reset page for next data row
            driver.get(url);
            Thread.sleep(1000);
        }
    }
}

