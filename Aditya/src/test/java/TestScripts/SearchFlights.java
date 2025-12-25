package TestScripts;

import java.io.IOException;
import java.util.Set;

import org.apache.commons.lang3.ArchUtils;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.Reporter;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import Base.BaseClass;
import Pages.GooglePage;
import Pages.PaytmFlightResults;
import Pages.PaytmHomepage;
import Utils.FileLib;
import Utils.UtilityClass;

@Listeners(utils.ListenerImplementation.class)
public class SearchFlights extends BaseClass {
	WebDriver driver = BaseClass.driver;
	PaytmFlightResults results ;
	UtilityClass wait=new UtilityClass();
	FileLib f=new FileLib();
	 @Test()
	 public void searchFlight() throws IOException, InterruptedException {
		 	String source = f.readPropertyData("source");
		 	String destination=f.readPropertyData("destination");
	        PaytmHomepage home = new PaytmHomepage(driver);
	        results = new PaytmFlightResults(driver);
	        wait.waitForElement(home.sourceInput);
	        home.enterSourceCity(source);
	        wait.waitForElement(home.destinationInput);
	        home.enterDestinationCity(destination);
	        home.chooseFirstDepartureDate();
	        home.clickSearchFlights();
	    }

	  @Test(dependsOnMethods = "searchFlight")
	  public void leastPrice() throws InterruptedException {
	        wait.waitForTitle("Paytm");
	        wait.waitForElement(results.flight1Name);
	        Reporter.log(
	            results.getFlight1Name() + " = " + results.getFlight1Price()
	        ,true);
	        Reporter.log(
	            results.getFlight2Name() + " = " + results.getFlight2Price()
	        ,true);
	    }

	    @Test(dependsOnMethods = "leastPrice")
	    public void newWindow() {
	        ((JavascriptExecutor) driver).executeScript("window.open('https://google.com')");
	        Set<String> all = driver.getWindowHandles();
	        for (String win : all) {
	            driver.switchTo().window(win);
	        }
	    }

	    @Test(dependsOnMethods = "newWindow")
	    public void navigateToInfrrd() throws InterruptedException {
	        GooglePage google = new GooglePage(driver);
	        google.search("infrrd.ai");
	        System.out.println("Complete the captcha - I am not a Robot");
	        wait.waitForTitle("infrrd.ai");
	        wait.waitForElement(google.infrrdLink);
	        google.clickInfrrdResult();
	        String actualTitle="Infrrd";
	        String title = driver.getTitle();
	        Assert.assertTrue(actualTitle.contains(title));
	        System.out.println("Test cases all passed");
	    }

}
