package Methods;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Get_Methods {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub

		WebDriver driver = new ChromeDriver();

		// BAsic get method
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		driver.manage().window().maximize();

		// Get title. it is display title of the page
		System.out.println("Titale is : " + driver.getTitle());

		// Source code get method. it is display source code of Website.
		System.out.println("Sorce code is : " + driver.getPageSource());

		// Most IMP Both
		// getWindowHandle. every time when we open web browser it is generate uniqe
		// window id
		// getWindowHandle and getWindowHandles are alsmost same

		System.out.println("Window ID 1 is : " + driver.getWindowHandle());

		// open new link so we can test getWindowHandles
		Thread.sleep(6000);
		driver.findElement(By.linkText("OrangeHRM, Inc")).click();

		// when we you getWindowHandles. it is display id of all tabs
		System.out.println("Window ID 2 is : " + driver.getWindowHandles());

		Thread.sleep(9000);
//		driver.close();
	}

}
