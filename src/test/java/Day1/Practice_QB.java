package Day1;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Practice_QB {
	/**
	 * @param args
	 * @throws InterruptedException
	 */
	public static void main(String[] args) throws InterruptedException {

		// get URL
		WebDriver driver = new EdgeDriver();
		driver.get(
				"https://accounts.intuit.com/app/sign-in?app_group=QBO&asset_alias=Intuit.devx.devx&app_environment=prod");
		driver.manage().window().maximize();

		// waiting element
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));

		// 1) Login Process
		WebElement emailField = wait.until(ExpectedConditions.visibilityOfElementLocated(
				By.xpath("//input[@id='iux-identifier-first-international-email-user-id-input']")));
		emailField.sendKeys("vishvaraj.codexlancers@gmail.com");

		WebElement submitButton1 = wait
				.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[@type='submit']")));
		submitButton1.click();

		WebElement passwordField = wait.until(ExpectedConditions
				.visibilityOfElementLocated(By.xpath("//input[@id='iux-password-confirmation-password']")));
		passwordField.sendKeys("Welcome@007");

		WebElement continueButton = wait
				.until(ExpectedConditions.elementToBeClickable(By.xpath("//span[contains(text(),'Continue')]")));
		continueButton.click();

		// 2) OTP Page (If Appears)
		try {
			WebElement otpButton = wait.until(ExpectedConditions
					.presenceOfElementLocated(By.xpath("//button[@data-testid='challengePickerOption_SMS_OTP']")));
			if (otpButton.isDisplayed()) {
				System.out.println("OTP page detected.\n");
				otpButton.click();

				WebElement otpInput = new WebDriverWait(driver, Duration.ofSeconds(30)).until(ExpectedConditions
						.presenceOfElementLocated(By.xpath("//input[@data-testid='VerifyOtpInput']")));

				System.out.println("Enter OTP in 20 seconds");
				Thread.sleep(20000);

				WebElement verifyOtpButton = wait.until(ExpectedConditions
						.elementToBeClickable(By.xpath("//button[@data-testid='VerifyOtpSubmitButton']")));
				verifyOtpButton.click();
			}
		} catch (Exception e) {
			System.out.println("OTP page did not appear");
		}

		// 3) Navigate to Invoices
		WebElement salesMenu = wait
				.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//span[normalize-space()='Sales']")));
		salesMenu.click();

		WebElement invoicesTab = wait.until(ExpectedConditions.presenceOfElementLocated(
				By.xpath("(//span[@class='tabbedNavItemLabel'][normalize-space()='Invoices'])[1]")));
		invoicesTab.click();

		// 4) Create Invoice
		Thread.sleep(000);
		WebElement createInvoiceButton = wait.until(
				ExpectedConditions.presenceOfElementLocated(By.xpath("//span[normalize-space()='Create invoice']")));
		createInvoiceButton.click();
		System.out.println("Create invoice page is open ");

		driver.switchTo().frame(0);

		// 5) Select Customer
		Thread.sleep(8000);
		WebElement customerDropdown = wait.until(
				ExpectedConditions.presenceOfElementLocated(By.xpath("//input[@id='idsDropdownTypeaheadTextField4']")));
		System.out.println("Customer drop down is open");

		// java script excuter
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("arguments[0];", customerDropdown);

		customerDropdown.click();

		WebElement customer = wait
				.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//span[contains(text(),'Arav')]")));
		customer.click();
		System.out.println("Customer is selected");

		// 6) Close Side Bar if needed
		Thread.sleep(3000);
		WebElement closebar = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath(
				"//div[contains(@class, 'txp-capability-closeBtn')]//button[@aria-label='Close']//*[name()='svg']")));
		closebar.click();
		System.out.println("Side bar is closed");

		// 7) Click line number "1"
		WebElement clicknumberElement = wait
				.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//div[normalize-space()='1']")));
		clicknumberElement.click();
		clicknumberElement.click();
		System.out.println("1 is selected in table");

		//

		try {
			// 8) Locate and click the cell (first row, 4th column)

			WebElement productCell = wait.until(ExpectedConditions
					.elementToBeClickable(By.xpath("//input[@id='idsDropdownTypeaheadTextField12']")));

			// Wait for the cell to finish updating
			Thread.sleep(1000);

			// Locate and click the cell again if needed (some UIs need a second click)
			productCell = wait.until(ExpectedConditions
					.elementToBeClickable(By.xpath("//input[@id='idsDropdownTypeaheadTextField12']")));
			productCell.click();
			System.out.println("Iteam drop down is open");

			// Selecting the item
			Thread.sleep(4000);
			WebElement iteamselected = wait
					.until(ExpectedConditions.elementToBeClickable(By.xpath("//span[normalize-space()='Concrete']")));
			iteamselected.click();
			// driver.findElement(By.xpath("//span[normalize-space()='Concrete']")).click();
			// driver.findElement(By.xpath("//span[normalize-space()='Concrete']")).click();
			System.out.println("Iteam is selected");

			// Review and send button
			Thread.sleep(4000);
			driver.findElement(By.xpath("//span[normalize-space()='Review and send']")).click();
			System.out.println("Invoice review");

			// Send invoice button
			Thread.sleep(6000);
			WebElement sendbtn = wait.until(
					ExpectedConditions.presenceOfElementLocated(By.xpath("//span[normalize-space()='Send invoice']")));
			sendbtn.click();
			System.out.println("Invoice send successfully ");

			// open in new tab

			/*
			 * js.executeScript("https://testqbic.advintek.com.my/login"); // Switch to the
			 * newly opened tab for (String tab : driver.getWindowHandles()) {
			 * driver.switchTo().window(tab); }
			 * System.out.println("Invoice factory opened in a new tab.");
			 */
			// Optionally, you can keep the browser open or close it after review:
			// driver.quit();

		} catch (Exception e) {
			e.printStackTrace();
		}
	}
}