package Date_Picker;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class Calender {

	public static void main(String[] args) throws InterruptedException {

		WebDriver driver = new EdgeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

		driver.get("https://jqueryui.com/datepicker/");
		driver.manage().window().maximize();

		driver.switchTo().frame(0);

		String month = "October";
		String Year = "2027";
		String day = "7";

		driver.findElement(By.xpath("//input[@id='datepicker']")).click();

		while (true) {

			// current date and time capture
			String currentmonth = driver.findElement(By.xpath("//span[@class='ui-datepicker-month']")).getText();
			String curentyear = driver.findElement(By.xpath("//span[@class='ui-datepicker-year']")).getText();

			// if month, year, match loop will beark
			if (currentmonth.equals(month) && curentyear.equals(Year)) {
				// break;
				// click on date

				driver.findElement(By.xpath("//a[normalize-space()='7']")).click();
			}
			// next button click
			driver.findElement(By.xpath("//span[@class='ui-icon ui-icon-circle-triangle-e']")).click();
		}

	}

}
