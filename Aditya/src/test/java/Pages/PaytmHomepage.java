package Pages;

import javax.swing.text.Utilities;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class PaytmHomepage {
	Utilities wait=new Utilities();
	
    @FindBy(id = "from")
    public WebElement sourceInput;

    @FindBy(id = "text-box")
    public WebElement citySearchBox;

    @FindBy(id = "popularCityName")
    public WebElement firstSuggestedCity;

    @FindBy(id = "destCode")
    public WebElement destinationInput;

    @FindBy(id = "departureDate")
    public WebElement departureDate;

    @FindBy(xpath = "(//table[@class='calendar'])[2]//tbody//td[1]")
    public WebElement firstAvailableDate;

    @FindBy(id = "flightSearch")
    public WebElement flightSearchBtn;

    public void enterSourceCity(String city) {
    	
    	wait.waitForElement(sourceInput);
        sourceInput.click();
        citySearchBox.sendKeys(city);
        wait.waitForEle(firstSuggestedCity);
        firstSuggestedCity.click();
    }

    public void enterDestinationCity(String city) {
        destinationInput.click();
        citySearchBox.sendKeys(city);
        wait.waitForEle(firstAvailableDate);
        firstSuggestedCity.click();
    }
    public PaytmHomepage(WebDriver driver) {
        PageFactory.initElements(driver, this);
    }

    public void chooseFirstDepartureDate() {
        departureDate.click();
        firstAvailableDate.click();
    }

    public void clickSearchFlights() {
        flightSearchBtn.click();
    }

}
