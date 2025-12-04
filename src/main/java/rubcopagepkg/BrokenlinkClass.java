package rubcopagepkg;

import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.List;
import org.openqa.selenium.*;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.aventstack.extentreports.Status;

import rubcobasepkg.RubcoBaseclass;

public class BrokenlinkClass {

    WebDriver driver;

    @FindBy(tagName = "a")
    List<WebElement> allLinks;
  

    public BrokenlinkClass(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    // Main method to check all links
    public void checkBrokenLinks() throws IOException {
    	System.out.println("Total Links Found: " + allLinks.size());

        RubcoBaseclass.test.log(Status.INFO, "Total links found: " + allLinks.size());

        for (WebElement link : allLinks) {

            String url = link.getAttribute("href");

            if (url == null || url.trim().isEmpty()) {
                RubcoBaseclass.test.log(Status.WARNING, "Skipping empty/missing URL");
                continue;
            }

            try {

                URL linkUrl = new URL(url);
                HttpURLConnection connection = (HttpURLConnection) linkUrl.openConnection();
                connection.setConnectTimeout(3000);
                connection.connect();

                int statusCode = connection.getResponseCode();

                if (statusCode >= 400) {
                    // BROKEN LINK
                	System.out.println("❌ BROKEN LINK: " + url + " → Status: " + statusCode);
                    RubcoBaseclass.test.log(Status.FAIL,
                            "❌ BROKEN LINK: " + url + " | Status: " + statusCode);

                    // screenshot
                    String path = RubcoBaseclass.screenshotMethod(driver,
                            "broken_link_" + statusCode);
                    RubcoBaseclass.test.addScreenCaptureFromPath(path);

                } else {
                    // VALID LINK
                    RubcoBaseclass.test.log(Status.PASS,
                            "✔ VALID LINK: " + url + " | Status: " + statusCode);

                }

            } catch (Exception e) {

                // URL ERROR
            	  System.out.println("⚠ ERROR LINK: " + url + " → " + e.getMessage());
                RubcoBaseclass.test.log(Status.FAIL,
                        "⚠ ERROR for URL: " + url + " | Exception: " + e.getMessage());

                String path = RubcoBaseclass.screenshotMethod(driver,
                        "error_URL");
                RubcoBaseclass.test.addScreenCaptureFromPath(path);
            }
        }
        System.out.println("========= BROKEN LINK CHECK COMPLETED =========");
        RubcoBaseclass.test.log(Status.INFO, "Broken link scan completed.");
    }
}
