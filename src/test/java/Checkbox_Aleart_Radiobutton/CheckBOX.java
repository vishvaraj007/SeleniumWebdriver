package Checkbox_Aleart_Radiobutton;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class CheckBOX {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		ChromeDriver driver = new ChromeDriver();

		driver.get("https://testautomationpractice.blogspot.com/");
		driver.manage().window().maximize();

		/*
		 * // select all checkBox List<WebElement> checkboxes = driver .findElements(By.
		 * xpath("//input[@class='form-check-input' and @type='checkbox']"));
		 * 
		 * for (int i = 0; i < checkboxes.size(); i++) { checkboxes.get(i).click(); }
		 */

		// Select lat three box
		/*
		 * List<WebElement> checkboxes = driver .findElements(By.
		 * xpath("//input[@class='form-check-input' and @type='checkbox']"));
		 * 
		 * for (int i = 4; i < checkboxes.size(); i++) { checkboxes.get(i).click(); }
		 */

		// first three
		List<WebElement> checkboxes = driver
				.findElements(By.xpath("//input[@class='form-check-input' and @type='checkbox']"));

		for (int i = 0; i < 3; i++) {
			checkboxes.get(i).click();
		}
	}
}
