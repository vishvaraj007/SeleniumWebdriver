package Methods;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Conditional_Method {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub

		WebDriver driver = new ChromeDriver();

		driver.get("https://demo.nopcommerce.com/search?q=iphone&cid=0&mid=0&advs=false&isc=false&sid=false");
		driver.manage().window().maximize();

		// Condition method only true false pass kare

		boolean status = driver.findElement(By.xpath("//img[@alt='nopCommerce demo store']")).isDisplayed();
		System.out.println("Status is : " + status);

		// Enable means search box pr clickkaryu che k nai

		boolean statuss = driver.findElement(By.xpath("//input[@id='small-searchterms']")).isEnabled();
		System.out.println("Status is : " + statuss);

		// Select Method male female check mate
		// mostly radio button ma use thai
		boolean statusss = driver.findElement(By.xpath("//input[@id='advs']")).isSelected();
		System.out.println("Status is : " + statusss);

		Thread.sleep(4000);
		driver.quit();
	}

}
