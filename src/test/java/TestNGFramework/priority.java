package TestNGFramework;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class priority {
	WebDriver driver;

	@BeforeTest
	public void driverSetup() {
		System.out.println("Driver Setup");

	}

	@Test(groups={"sanity"})
	public void calculateBMI() {

		System.out.println("sanity");
	}

	@Test(groups="Regression")
	public void calcuateMethod() {
		System.out.println("Regression");
	}

	@Test(groups="Smoke")
	public void calcuateMethods() {
		System.out.println("Smoke");
	}

	@AfterTest
	public void tearDown() {
		System.out.println("Tear Down");
	}

}
