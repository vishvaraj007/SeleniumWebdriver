package Day1;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class Basic_Setup {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub

		// Call to Web browser
		WebDriver driver = new EdgeDriver();

		driver.navigate().to("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5000));

		driver.findElement(By.xpath("//a[normalize-space()='OrangeHRM, Inc']")).click();

		// for capturing the window id
		Set<String> windowid = driver.getWindowHandles();

		List<String> windowList = new ArrayList<>(windowid);

		String parentID = windowList.get(0);
		String childID = windowList.get(1);

		// switch to child
		// video number 28 ....40 minutes
		driver.switchTo().window(childID);
		System.out.print(driver.getTitle());

		// ======================================================================
		// Call to Web browser link
		// refresh code
		// navigate use thai
		// driver.navigate().to("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");

		// driver.manage().window().maximize();

		/*
		 * Thread.sleep(4000); driver.navigate().refresh();
		 */

		// Create variable for if condition
		/*
		 * String act = driver.getTitle();
		 * 
		 * if (act.equals("YouTube")) { System.out.println("Valid titile"); } else {
		 * System.out.println("Invalid titile"); }
		 */
		// used to close the web browser
		// driver.close();

		// ========================
	}

}
