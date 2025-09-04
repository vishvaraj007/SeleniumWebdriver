package Day1;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;

public class Elements {
	public static void main(String[] args) {
		// TODO Auto-generated method stub

		EdgeDriver driver = new EdgeDriver();

		driver.get("https://www.youtube.com/");
		driver.manage().window().maximize();

		// Checking element in Search bar
		/*
		 * driver.findElement(By.name("search_query")).sendKeys("java full course");
		 * driver.findElement(By.name("search_query")).sendKeys(Keys.ENTER);
		 */

		// checking it is displayed or not using Yes & No

		boolean displaystatuscheck = driver.findElement(By.id("logo-icon")).isDisplayed();
		System.out.println(displaystatuscheck);

		// Checking link tax and partial link tax. partial link tax means proper
		// discription nai hoi, name nu khali thoru idea hoi to chale. link tax ma
		// proper
		// name lakhavu pde.

		driver.findElement(By.linkText("History")).sendKeys(Keys.ENTER);

		// Tagname & class group of elemant mate use thai (findElement ma 's' lage and
		// list use thai as data type)

		List<WebElement> checktotaList = driver.findElements(By.tagName("iron-iconset-svg"));

		System.out.println("Total number :" + checktotaList.size());
	}
}