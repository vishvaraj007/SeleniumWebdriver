package Methods;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Wait_Methods {

	public static void main(String[] args) {

		// ======================Explicit nu example======================

		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();

		// First wait method create karvi pde .
		// pchi ane call kri shakai jyare use karvi hoi tyare

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5000));

		driver.get(
				"https://accounts.intuit.com/app/sign-in?app_group=QBO&asset_alias=Intuit.devx.devx&app_environment=prod");

		WebElement clicksearch = driver
				.findElement(By.xpath("//input[@id='iux-identifier-first-international-email-user-id-input']"));
		clicksearch.sendKeys("vishvaraj.codexlancers@gmail.com");

		WebElement clicksub1 = driver.findElement(By.xpath("//button[@type='submit']"));
		clicksub1.click();

		// Wait method set kri ne call kari che
		// until means if condition but ama unitle kri ne use karvu pde
		// element visible nai hoi tya sudhi wait kre a

		WebElement clicksearch2 = wait.until(ExpectedConditions
				.visibilityOfElementLocated(By.xpath("//input[@id='iux-password-confirmation-password']")));

		clicksearch2.sendKeys("Welcome@007");

		// WebElement clicksearch2 =
		// driver.findElement(By.xpath("//input[@id='iux-password-confirmation-password']"));

		WebElement clicksub2 = driver.findElement(By.xpath("//span[contains(text(),'Continue')]"));
		clicksub2.click();

		// ===========================Implicate Wait example===========

		/*
		 * WebDriver driver = new ChromeDriver(); driver.manage().window().maximize();
		 * 
		 * // Ek var aa line declear karvi pde khali. a bdha ma check kre
		 * driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5000));
		 * 
		 * driver.get(
		 * "https://accounts.intuit.com/app/sign-in?app_group=QBO&asset_alias=Intuit.devx.devx&app_environment=prod"
		 * );
		 * 
		 * WebElement clicksearch = driver .findElement(By.xpath(
		 * "//input[@id='iux-identifier-first-international-email-user-id-input']"));
		 * clicksearch.sendKeys("info@advintek.com.my");
		 * 
		 * WebElement clicksub1 =
		 * driver.findElement(By.xpath("//button[@type='submit']")); clicksub1.click();
		 * 
		 * WebElement clicksearch2 = driver.findElement(By.xpath(
		 * "//input[@id='iux-password-confirmation-password']"));
		 * clicksearch2.sendKeys("Eta@12345");
		 * 
		 * WebElement clicksub2 =
		 * driver.findElement(By.xpath("//span[contains(text(),'Continue')]"));
		 * clicksub2.click();
		 */

		// ======================================================================================================
	}

}
