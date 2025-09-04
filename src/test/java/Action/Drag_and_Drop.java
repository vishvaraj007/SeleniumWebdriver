package Action;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Drag_and_Drop {

	public static void main(String[] args) {

		WebDriver driver = new ChromeDriver();
		driver.get("https://demo.guru99.com/test/drag_drop.html");
		driver.manage().window().maximize();

		WebElement source = driver.findElement(By.xpath("//a[normalize-space()='BANK']"));
		WebElement target = driver.findElement(By.xpath("//div[@id='shoppingCart1']"));

		Actions action = new Actions(driver);

		action.dragAndDrop(source, target).build().perform();
	}

}
