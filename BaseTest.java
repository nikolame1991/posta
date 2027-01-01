package tests;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import driver.DriverFactory;

//Base TestNG test lifecycle managing WebDriver setup and cleanup per test method
public class BaseTest {

	// Initializes a thread-safe WebDriver instance before each test
	@BeforeMethod
	public void setUp() {
		DriverFactory.initDriver();
	}

	// Quits and cleans up the WebDriver instance after each test
	@AfterMethod
	public void tearDown() {
		DriverFactory.quitDriver();
	}
}
