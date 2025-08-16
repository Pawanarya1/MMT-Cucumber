package stepDefinitions;

import java.io.File;
import java.io.IOException;
import java.util.logging.FileHandler;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.SearchFlightPage;

public class SearchFlights {
 WebDriver driver = new ChromeDriver();
 SearchFlightPage page = new SearchFlightPage(driver);
 
 
 @Given("I am on landing page")
 public void i_am_on_landing_page() {
	 driver.get("https://www.makemytrip.com/");
		driver.manage().window().maximize();
 }

@Given("I am on homepage")
public void i_am_on_homepage() {
		page.closeLoginPopup();
    	
}
@When("^I search flights from (.+) to (.+) on (.+) (.+)$")
public void i_search_flights_from_to_on(String fromCity, String toCity, String Month, String Day) throws InterruptedException, IOException  {
    
	page.selectFromCity(fromCity);
	page.selectToCity(toCity);
	page.selectDepartureDate(Month, Day);
	File Screenshot = ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
	File Path = new File ("screenshots/page.png");
	FileUtils.copyFile(Screenshot, Path);
	page.hitSearchBtn();
}
@Then("I get the cheapest flight details")
public void I_get_the_cheapest_flight_details() {
	 
	
}
	
}
