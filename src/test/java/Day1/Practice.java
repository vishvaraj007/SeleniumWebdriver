package Day1;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class Practice {

	WebDriver driver;

	@BeforeClass
	void setup() {
		driver = new ChromeDriver();

	}

	@Test(dataProvider = "loginData")
	void idpass(String username, String password, String domain) throws InterruptedException {
		driver.get("https://dev.advintek.com.my:645/");
		driver.manage().window().maximize();

		Thread.sleep(1000); // optional wait

		driver.findElement(By.id("exampleInputEmail1")).clear();
		driver.findElement(By.id("exampleInputEmail1")).sendKeys(username);

		driver.findElement(By.id("exampleInputPassword1")).clear();
		driver.findElement(By.id("exampleInputPassword1")).sendKeys(password);

		driver.findElement(By.id("exampleInputDomain1")).clear();
		driver.findElement(By.id("exampleInputDomain1")).sendKeys(domain);

		Thread.sleep(2000); // optional wait

		driver.findElement(By.xpath("//button[normalize-space()='Login']")).click();
		Thread.sleep(4000); // wait for page load

		boolean loginSuccess = driver.findElement(By.xpath("//h2[@class='welcome-heading']")).isDisplayed();

		if (loginSuccess == true) {
			Thread.sleep(1000);
			driver.findElement(By.xpath("//span[normalize-space()='Log Out']")).click();
			Thread.sleep(2000);
			driver.findElement(By.xpath("//button[normalize-space()='Yes, log me out!']")).click();
		} else {

			Thread.sleep(6000);
			Assert.fail();

		}
	}

	@AfterClass
	void teardown() {
		driver.close();
	}

	@DataProvider(name = "loginData")
	Object[][] loginTestData() {
		Object data[][] = { { "superadmin", "admin", "demo" }, { "", "", "demo" }, { "superadmin", "admin", "vpb" },
				{ "wronguser", "wrongpass", "demo" }, { "superadmin", "admin", "sage" }, };
		return data;
	}
}
