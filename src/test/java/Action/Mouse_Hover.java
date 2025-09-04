package Action;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Mouse_Hover {

	public static void main(String[] args) throws InterruptedException {

		// Initialize WebDriver
		WebDriver driver = new ChromeDriver();

		// Open Flipkart
		driver.get("https://www.flipkart.com");
		driver.manage().window().maximize();

		// Hover on "Fashion" menu
		Thread.sleep(3000);
		WebElement fashionMenu = driver.findElement(By.xpath("//span[normalize-space()='Login']"));

		Actions actions = new Actions(driver);
		actions.moveToElement(fashionMenu).perform();

	}
}

/*
 * WebDriver driver = new ChromeDriver();
 * driver.get("https://demoqa.com/tool-tips");
 * driver.manage().window().maximize();
 * 
 * WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
 * 
 * // Locate the element WebElement hoverButton =
 * driver.findElement(By.id("toolTipButton"));
 * 
 * // Perform hover action Actions actions = new Actions(driver);
 * actions.moveToElement(hoverButton).build().perform();
 * 
 * // Optionally wait and close try { Thread.sleep(3000); // just to see the
 * tooltip } catch (InterruptedException e) { e.printStackTrace(); }
 * driver.close();
 */
