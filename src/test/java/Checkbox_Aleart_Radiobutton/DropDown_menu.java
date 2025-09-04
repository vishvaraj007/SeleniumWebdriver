package Checkbox_Aleart_Radiobutton;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.Select;

public class DropDown_menu {

	public static void main(String[] args) {

		WebDriver driver = new EdgeDriver();
		// WebDriverWait mywait = new WebDriverWait(driver, Duration.ofSeconds(20));

		driver.get("https://testautomationpractice.blogspot.com/");
		driver.manage().window().maximize();

		WebElement selectdrop = driver.findElement(By.xpath("//select[@id='country']"));
		Select selectiteam = new Select(selectdrop);

		// selected by name
		selectiteam.selectByVisibleText("Japan");

		// select ny id
		// selectiteam.selectByValue("Japan");

		// select by index
		// selectiteam.selectByIndex(2);
	}

}
