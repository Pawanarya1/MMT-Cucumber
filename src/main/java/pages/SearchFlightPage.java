package pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class SearchFlightPage {
	WebDriver driver;
	WebDriverWait wait;

	//Constructor
	
public SearchFlightPage(WebDriver driver) {
	this.driver = driver;
	wait = new WebDriverWait(driver,Duration.ofSeconds(10));
	
}
	
	private By closePopup = By.className("commonModal__close");
	private By insertfromCity = By.id("fromCity");
	private By insertToCity  = By.id("toCity");
	private By searchBtn = By.xpath("//a[contains(text(), 'Search')]");

	
	
	
	public void closeLoginPopup() {
		wait.until(ExpectedConditions.elementToBeClickable(closePopup)).click();
		
	}
	
	public void selectFromCity(String fromCity) {
		driver.findElement(insertfromCity).sendKeys(fromCity);
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//span[contains(text(), '"+fromCity+"')]"))).click();
	}
	public void selectToCity(String toCity) {
		driver.findElement(insertToCity).sendKeys(toCity);
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//span[contains(text(), '"+toCity+"')]"))).click();
		
	}

	public void selectDepartureDate(String Month, String Day) throws InterruptedException {
		
		WebElement chooseDate = wait.until(ExpectedConditions.visibilityOfElementLocated(
		By.xpath(
	"//div[contains(text(), '"+Month+" 2025')]/ancestor::div[@class = 'DayPicker-Month']//p[contains(text(), '"+Day+"')]")));
	
	chooseDate.click();
	}
	
	public void hitSearchBtn (){
		
		driver.findElement(searchBtn).click();
	}
	
	
	
}
