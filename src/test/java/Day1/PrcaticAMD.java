package Day1;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class PrcaticAMD {
	public static void main(String[] args) throws InterruptedException {

		WebDriver driver = new ChromeDriver();
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(400));

		driver.get("youtubr.com");
		driver.manage().window().maximize();

		// wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[@type='submit']"))).click();

		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//fef"))).click();

		WebElement democElement = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("fhsdfgkj")));

		democElement.sendKeys("fsdf");
		driver.findElement(By.id("input[@class='select']"));

		WebElement demo = driver.findElement(By.xpath("ggrsdf"));
		demo.sendKeys("gufdwh0");
		demo.click();

	}
}
