package Checkbox_Aleart_Radiobutton;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Alert_Box {

	public static void main(String[] args) throws InterruptedException {

		/*
		 * WebDriver driver = new EdgeDriver(); WebDriverWait wait = new
		 * WebDriverWait(driver, Duration.ofSeconds(20));
		 * 
		 * driver.get("https://the-internet.herokuapp.com/javascript_alerts");
		 * driver.manage().window().maximize();
		 * 
		 * driver.findElement(By.
		 * xpath("//button[normalize-space()='Click for JS Alert']")).click();
		 * 
		 * Alert myalert = driver.switchTo().alert();
		 * System.out.println(myalert.getText()); Thread.sleep(3000);
		 * 
		 * // accept ni jagya pr dismiss kre atle alert cancel thai jai
		 * myalert.accept();
		 */

		// ========================================
		// ---------IMP---------------
		// How to handle alert without using switch
		// => using explicit time

		WebDriver driver = new EdgeDriver();
		WebDriverWait mywait = new WebDriverWait(driver, Duration.ofSeconds(20));

		driver.get("https://the-internet.herokuapp.com/javascript_alerts");
		driver.manage().window().maximize();

		driver.findElement(By.xpath("//button[normalize-space()='Click for JS Confirm']")).click();

		Alert myalert = mywait.until(ExpectedConditions.alertIsPresent());
		Thread.sleep(3000);
		myalert.accept();
		// ========================================
	}

}
