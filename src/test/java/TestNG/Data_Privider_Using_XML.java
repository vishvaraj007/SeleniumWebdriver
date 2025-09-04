package TestNG;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.AssertJUnit;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class Data_Privider_Using_XML {

	// alag alag user name and pass thi login checking
	// multi browser testing
	// testing.xml sathe marge kri che file
	// testing .xml ne run karvani

	WebDriver driver;

	@BeforeClass
	@Parameters("browser")
	void setup(String br) throws InstantiationException {
		switch (br.toLowerCase()) {
		case "chrome":
			driver = new ChromeDriver();
			break;
		case "firefox":
			driver = new FirefoxDriver();
			break;
		case "edge":
			driver = new EdgeDriver();
			break;
		default:
			System.out.println("Invalid browser: " + br);
			throw new IllegalArgumentException("Invalid browser");
		}
	}

	@Test(dataProvider = "loginData")
	void idpass(String username, String password, String domain) throws InterruptedException {
		driver.get("https://dev.advintek.com.my:643/");
		driver.manage().window().maximize();

		Thread.sleep(1000);

		driver.findElement(By.id("exampleInputEmail1")).clear();
		driver.findElement(By.id("exampleInputEmail1")).sendKeys(username);

		driver.findElement(By.id("exampleInputPassword1")).clear();
		driver.findElement(By.id("exampleInputPassword1")).sendKeys(password);

		driver.findElement(By.id("exampleInputDomain1")).clear();
		driver.findElement(By.id("exampleInputDomain1")).sendKeys(domain);

		Thread.sleep(2000);

		driver.findElement(By.xpath("//button[normalize-space()='Login']")).click();
		Thread.sleep(4000);

		boolean loginSuccess = false;
		try {
			loginSuccess = driver.findElement(By.xpath("//h2[@class='welcome-heading']")).isDisplayed();
		} catch (Exception e) {
			loginSuccess = false; // element nahi mila matlab login fail
		}

		if (loginSuccess) {
			System.out.println("Login Success");
			Thread.sleep(1000);
			driver.findElement(By.xpath("//span[normalize-space()='Log Out']")).click();
			Thread.sleep(2000);
			driver.findElement(By.xpath("//button[normalize-space()='Yes, log me out!']")).click();
		} else {
			System.out.println("Login Fail"); // ← ab ye print hoga
			try {
				driver.findElement(By.xpath("//button[normalize-space()='OK']")).click();
				Thread.sleep(2000);
			} catch (Exception e) {
				System.out.println("OK button not found after login fail");
			}
			AssertJUnit.fail();
		}

	}

	@AfterClass
	void teardown() {
		driver.quit();
	}

	@DataProvider(name = "loginData", indices = { 0, 1, 2, 3, 4 })
	Object[][] loginTestData() {
		return new Object[][] { { "superadmin", "admin", "demo" }, { "", "", "demo" }, { "superadmin", "admin", "vpb" },
				{ "wronguser", "wrongpass", "demo" }, { "superadmin", "admin", "sage" } };
	}
}
