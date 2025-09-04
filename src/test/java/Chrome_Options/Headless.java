package Chrome_Options;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;

public class Headless {

	public static void main(String[] args) {

		ChromeOptions options = new ChromeOptions();
		options.addArguments("--headless=new");

		WebDriver driver = new ChromeDriver(options);
		driver.get("https://testautomationpractice.blogspot.com/");
		driver.manage().window().maximize();

		WebElement doubleclickElement = driver.findElement(By.xpath("// button[normalize-space()='Copy Text']"));

		Actions actions = new Actions(driver);

		actions.doubleClick(doubleclickElement).build().perform();

		System.out.println("Double click done");

		driver.quit();

	}

}
