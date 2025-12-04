package rubcopagepkg;

import java.util.List;

import org.openqa.selenium.*;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.aventstack.extentreports.Status;

import rubcobasepkg.RubcoBaseclass;

public class RubcoHomePageClass {

    WebDriver driver;

    @FindBy(xpath="//img[@alt='Logo']")
    WebElement logo;
    //@FindBy(xpath = "//*[@id=\"menu-item-61\"]/a")public 	 WebElement homeicon;
    @FindBy(xpath = "//*[@id=\"menu-item-67\"]/a") public WebElement shopicon;
    @FindBy(xpath = "//*[@id=\"menu-item-651\"]/a")public  WebElement aboutusicon;
    @FindBy(xpath = "//*[@id=\"menu-item-1900\"]/a") public WebElement ourstoreicon;
    @FindBy(xpath = "//*[@id=\"menu-item-670\"]/a")public WebElement contanctusicon;
    

   

    public RubcoHomePageClass(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    // ---------------------------
    // CHECK TITLE
    // ---------------------------
    public void checkTitle() throws Exception {
        String expected = "Buy Mattress and Furniture Online | Kerala state Rubber Co-operative Limited";
        String actual   = driver.getTitle();

        System.out.println("Page Title: " + actual);

        if(actual.equals(expected)) {
            RubcoBaseclass.test.log(Status.PASS, "Title matched");
        } else {
            RubcoBaseclass.test.log(Status.FAIL, "Title not matched. Actual: " + actual);
            String shot = RubcoBaseclass.screenshotMethod(driver, "title_fail");
            RubcoBaseclass.test.addScreenCaptureFromPath(shot);
        }
    }

    // ---------------------------
    // CHECK LOGO
    // ---------------------------
    public void checkLogo() throws Exception {

        if(logo.isDisplayed()) {
            RubcoBaseclass.test.log(Status.PASS, "Logo is displayed");
        } else {
            RubcoBaseclass.test.log(Status.FAIL, "Logo not displayed");
            String shot = RubcoBaseclass.screenshotMethod(driver, "logo_fail");
            RubcoBaseclass.test.addScreenCaptureFromPath(shot);
        }
    }

  
    public void checkClickableAndNavigation(WebElement element, String expectedUrlPart, String elementName) throws Exception {

        // Check clickable
        try {
            element.isDisplayed();
            element.isEnabled();
            RubcoBaseclass.test.log(Status.INFO, elementName + " is clickable");
        } catch (Exception e) {
            RubcoBaseclass.test.log(Status.FAIL, elementName + " is NOT clickable");
            String shot = RubcoBaseclass.screenshotMethod(driver, elementName + "_not_clickable");
            RubcoBaseclass.test.addScreenCaptureFromPath(shot);
            return;  // stop here
        }

        // Now click
        element.click();
        Thread.sleep(2000);

        // Navigation check
        String currentUrl = driver.getCurrentUrl();

        if (currentUrl.toLowerCase().contains(expectedUrlPart.toLowerCase())) {
            RubcoBaseclass.test.log(Status.PASS,
                    elementName + " navigation successful → " + currentUrl);

        } else {
            RubcoBaseclass.test.log(Status.FAIL,
                    elementName + " navigation FAILED. Expected URL to contain: " 
                    + expectedUrlPart + " | Actual URL: " + currentUrl);

            String shot = RubcoBaseclass.screenshotMethod(driver, elementName + "_nav_fail");
            RubcoBaseclass.test.addScreenCaptureFromPath(shot);
        }

        driver.navigate().back();
        Thread.sleep(1500);
    }

    }

