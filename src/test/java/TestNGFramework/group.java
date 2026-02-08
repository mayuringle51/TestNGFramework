package TestNGFramework;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class group {
	WebDriver driver;

	@BeforeTest
	public void driverSetup() {
		System.out.println("Driver Setup");

	}

	@Test(priority = 2)
	public void calculateBMI() {

		System.out.println("Priority 2");
	}

	@Test(priority = 1)
	public void calcuateMethod() {
		System.out.println("Priority 1");
	}

	@Test(priority = 0)
	public void calcuateMethods() {
		System.out.println("Priority 3");
	}

	@AfterTest
	public void tearDown() {
		System.out.println("Tear Down");
	}

}
