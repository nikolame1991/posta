package driver;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

//Thread-safe WebDriver factory supporting parallel TestNG execution
public class DriverFactory {

	private static final ThreadLocal<WebDriver> driver = new ThreadLocal<>();

	// Creates and stores a maximized ChromeDriver instance for the current thread
	public static void initDriver() {
		ChromeOptions options = new ChromeOptions();
		options.addArguments("--start-maximized");
		driver.set(new ChromeDriver(options));
	}

	// Returns the WebDriver instance bound to the current thread
	public static WebDriver getDriver() {
		return driver.get();
	}

	// Quits the current thread's WebDriver and removes its ThreadLocal entry
	public static void quitDriver() {
		if (driver.get() != null) {
			driver.get().quit();
			driver.remove();
		}
	}
}