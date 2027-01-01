package pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import driver.DriverFactory;

//Base Page Object providing shared WebDriver, explicit wait, and common element actions
public class BasePage {

	protected WebDriver driver;
	protected WebDriverWait wait;

	// Initializes driver from DriverFactory and configures default explicit wait
	// timeout
	public BasePage() {
		this.driver = DriverFactory.getDriver();
		this.wait = new WebDriverWait(driver, Duration.ofSeconds(30));
	}

	// Waits until the element matching the locator is visible and returns it
	protected WebElement waitForVisible(By locator) {
		return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
	}

	// Waits for visibility and clicks the element
	protected void click(By locator) {
		waitForVisible(locator).click();
	}

	// Clears the input field and types the given text after waiting for visibility
	protected void type(By locator, String text) {
		WebElement element = waitForVisible(locator);
		element.clear();
		element.sendKeys(text);
	}
}
