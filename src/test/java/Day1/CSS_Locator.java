package Day1;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;

public class CSS_Locator {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub

		EdgeDriver driver = new EdgeDriver();

		driver.get("https://demo.nopcommerce.com/");
		driver.manage().window().maximize();

		// input is tag-name and small-searchterms is id.

		WebElement clicksearch = driver.findElement(By.cssSelector("input#small-searchterms"));
		clicksearch.sendKeys("iphone");
		clicksearch.submit();

		// thread add kare atle "public static void main(String[] args)" line ma "throws
		// InterruptedException" add karvu pde

		Thread.sleep(5000);
		// driver.quit();
	}

}
