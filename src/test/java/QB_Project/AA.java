package QB_Project;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class AA {

	public static void main(String[] args) throws InterruptedException {

		// Initialize the WebDriver (Edge in this case)
		WebDriver driver = new ChromeDriver();
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));

		JavascriptExecutor js = (JavascriptExecutor) driver;
		// Open the URL and maximize the window
		driver.get(
				"https://accounts.intuit.com/app/sign-in?app_group=QBO&asset_alias=Intuit.devx.devx&app_environment=prod");
		driver.manage().window().maximize();

		// Wait for the page to load completely
		waitForPageLoad(driver);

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

		waitForPageLoad(driver);

		// Wait until the spinner disappears (if any)
		wait.until(ExpectedConditions.invisibilityOfElementLocated(
				By.xpath("//*[@id='web-shell-spinner' or @class='has-background hide-spinner']")));

		// 3) Navigate to Invoices
		WebElement salesMenu = wait
				.until(ExpectedConditions.elementToBeClickable(By.xpath("//span[normalize-space()='Sales']")));
		salesMenu.click();
		System.out.println("Sales is selected from side menu");

		waitForPageLoad(driver);
		WebElement invoicesTab = wait.until(ExpectedConditions.elementToBeClickable(
				By.xpath("(//span[@class='tabbedNavItemLabel'][normalize-space()='Invoices'])[1]")));
		invoicesTab.click();
		System.out.println("Invoice option selected from top menu");

		// 4) Create Invoice
		waitForPageLoad(driver);
		WebElement createInvoiceButton = wait
				.until(ExpectedConditions.elementToBeClickable(By.xpath("//span[normalize-space()='Create invoice']")));
		createInvoiceButton.click();
		System.out.println("Create new invoice button clicked");

		// 5) Select Customer
		waitForPageLoad(driver);
		System.out.println("Customer is checking.");
		WebElement customerDropdown = wait.until(
				ExpectedConditions.presenceOfElementLocated(By.xpath("//input[@id='idsDropdownTypeaheadTextField4']")));

		System.out.println("Customer is loeaded.");
		// waitForPageLoad(driver);
		js.executeScript("arguments[0].click()", customerDropdown);

		System.out.println("Customer is clicked.");

		// waitForPageLoad(driver);
		WebElement customer = wait
				.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//span[contains(text(),'Arav')]")));
		customer.click();
		System.out.println("Customer is selected.");

		// 6) Close Side Bar if needed

		WebElement closebar = wait.until(ExpectedConditions.presenceOfElementLocated(
				By.xpath("//div[@class='txp-capability-closeBtn-Q9kg2']//button[@aria-label='Close']")));
		closebar.click();
		System.out.println("Side bar is closed.");

		// ======================================================================

		/*
		 * Select selectiteam = new Select(selectdrop);
		 * 
		 * // selected by name selectiteam.selectByVisibleText("Japan");
		 */
		// ======================================================================
		// 7) Select Item from Dropdown
		WebElement iteambox = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("(//td[@role='cell'])[4]")));
		System.out.println("Item dropdown is hovered 0.");

		Actions actions = new Actions(driver);
		actions.moveToElement(iteambox).build().perform();
		System.out.println("Item dropdown is hovered.");

		iteambox.click();
		System.out.println("Item dropdown is hovered is clicked.");

		WebElement designItem = wait
				.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//span[normalize-space()='Design']")));
		System.out.println("Item 'Design' is in view.");

		// Optional scroll + JS click
		// js.executeScript("arguments[0].scrollIntoView(true);", designItem);
		// Thread.sleep(1000);
		// designItem.click();
		js.executeScript("arguments[0].click();", designItem);

		/*
		 * // inteam box WebElement iteambox =
		 * driver.findElement(By.xpath("(//td[@role='cell'])[4]"));
		 * System.out.println("Item dropdown is hovered 0.");
		 * 
		 * Actions actions = new Actions(driver);
		 * actions.moveToElement(iteambox).build().perform();
		 * System.out.println("Item dropdown is hovered."); iteambox.click();
		 * System.out.println("Item dropdown is hovered is clicked.");
		 * 
		 * // **Scroll to the item using JavaScript**
		 * 
		 * WebElement designItem = wait
		 * .until(ExpectedConditions.presenceOfElementLocated(By.xpath(
		 * "//span[normalize-space()='Design']"))); //
		 * js.executeScript("arguments[0].scrollIntoView(true);", designItem);
		 * System.out.println("Item 'Design' is in view.");
		 * js.executeScript("arguments[0].click()", designItem);
		 * 
		 * // Click on the item (using the click action directly) // designItem.click();
		 * System.out.println("Item 'Design' is selected.");
		 */
		// waitForPageLoad(driver);

		WebElement reviewAndSendBtn = wait.until(
				ExpectedConditions.elementToBeClickable(By.xpath("//span[normalize-space()='Review and send']")));
		Thread.sleep(3000);
		reviewAndSendBtn.click();
		// js.executeScript("arguments[0].click()", reviewAndSendBtn);

		// reviewAndSendBtn.click();
		System.out.println("Review and send button clicked.");

		// Click "Send Invoice" button with retry logic

		// div[@class="txp-capability-actionButton-es8gr
		// txp-capability-sendModeFooter-ivBGF"]//button[1]

		waitForPageLoad(driver);
		WebElement sendInvoiceBtn = wait
				.until(ExpectedConditions.elementToBeClickable(By.xpath("//span[normalize-space()='Send invoice']")));
		js.executeScript("arguments[0].click()", sendInvoiceBtn);

		sendInvoiceBtn.click();
		System.out.println("Send button clicked.");

		driver.switchTo().newWindow(WindowType.TAB);

		driver.get("https://testqbic.advintek.com.my/login");
		sendInvoiceBtn.click();

	}

	/**
	 * Utility method to wait for the page to load completely. Uses a lambda
	 * expression with JavascriptExecutor.
	 */
	private static void waitForPageLoad(WebDriver driver) {
		new WebDriverWait(driver, Duration.ofSeconds(30)).until(webDriver -> ((JavascriptExecutor) webDriver)
				.executeScript("return document.readyState").equals("complete"));
	}
}

/*
 * package QB_Project;
 * 
 * import java.time.Duration;
 * 
 * import org.openqa.selenium.By; import org.openqa.selenium.JavascriptExecutor;
 * import org.openqa.selenium.WebDriver; import org.openqa.selenium.WebElement;
 * import org.openqa.selenium.edge.EdgeDriver; import
 * org.openqa.selenium.support.ui.ExpectedConditions; import
 * org.openqa.selenium.support.ui.WebDriverWait;
 * 
 * public class AA { XXX public static void main(String[] args) throws
 * InterruptedException {
 * 
 * // get URL WebDriver driver = new EdgeDriver();
 * 
 * driver.get(
 * "https://accounts.intuit.com/app/sign-in?app_group=QBO&asset_alias=Intuit.devx.devx&app_environment=prod"
 * ); driver.manage().window().maximize();
 * 
 * // Wait for document.readyState to be 'complete' wait.until(webDriver ->
 * ((JavascriptExecutor) webDriver).executeScript("return document.readyState")
 * .equals("complete"));
 * 
 * waitForPageLoad(driver);
 * 
 * 
 * new WebDriverWait(driver, Duration.ofSeconds(30)).until( wait ->
 * ((JavascriptExecutor)
 * wait).executeScript("return document.readyState").equals("complete"));
 * 
 * waitForPageLoad(driver);
 * 
 * 
 * // waiting element WebDriverWait wait = new WebDriverWait(driver,
 * Duration.ofSeconds(30));
 * 
 * // page loading wait.until((ExpectedCondition<Boolean>) wd ->
 * ((JavascriptExecutor)
 * wd).executeScript("return document.readyState").equals("complete")
 * 
 * // 1) Login Process WebElement emailField =
 * wait.until(ExpectedConditions.visibilityOfElementLocated( By.xpath(
 * "//input[@id='iux-identifier-first-international-email-user-id-input']")));
 * emailField.sendKeys("vishvaraj.codexlancers@gmail.com");
 * 
 * WebElement submitButton1 = wait
 * .until(ExpectedConditions.elementToBeClickable(By.xpath(
 * "//button[@type='submit']"))); submitButton1.click();
 * 
 * WebElement passwordField = wait.until(ExpectedConditions
 * .visibilityOfElementLocated(By.xpath(
 * "//input[@id='iux-password-confirmation-password']")));
 * passwordField.sendKeys("Welcome@007");
 * 
 * WebElement continueButton = wait
 * .until(ExpectedConditions.elementToBeClickable(By.xpath(
 * "//span[contains(text(),'Continue')]"))); continueButton.click();
 * 
 * // 2) OTP Page (If Appears) try { WebElement otpButton =
 * wait.until(ExpectedConditions .presenceOfElementLocated(By.xpath(
 * "//button[@data-testid='challengePickerOption_SMS_OTP']"))); if
 * (otpButton.isDisplayed()) { System.out.println("OTP page detected.\n");
 * otpButton.click();
 * 
 * WebElement otpInput = new WebDriverWait(driver,
 * Duration.ofSeconds(30)).until(ExpectedConditions
 * .presenceOfElementLocated(By.xpath("//input[@data-testid='VerifyOtpInput']"))
 * );
 * 
 * System.out.println("Enter OTP in 20 seconds"); Thread.sleep(20000);
 * 
 * WebElement verifyOtpButton = wait.until(ExpectedConditions
 * .elementToBeClickable(By.xpath(
 * "//button[@data-testid='VerifyOtpSubmitButton']"))); verifyOtpButton.click();
 * } } catch (Exception e) { System.out.println("OTP page did not appear"); }
 * 
 * // Wait until the spinner disappears
 * wait.until(ExpectedConditions.invisibilityOfElementLocated(
 * By.id("//*[@id='web-shell-spinner' or @class='has-background hide-spinner']")
 * ));
 * 
 * // 3) Navigate to Invoices // ----- WebElement salesMenu = wait
 * .until(ExpectedConditions.elementToBeClickable(By.xpath(
 * "//span[normalize-space()='Sales']"))); salesMenu.click();
 * System.out.println("Sale is selected from side manu");
 * 
 * // ---- WebElement invoicesTab =
 * wait.until(ExpectedConditions.elementToBeClickable( By.xpath(
 * "(//span[@class='tabbedNavItemLabel'][normalize-space()='Invoices'])[1]")));
 * invoicesTab.click(); System.out.println("Invoice option selected from Top ");
 * 
 * // 4) Create Invoice
 * 
 * WebElement createInvoiceButton = wait
 * .until(ExpectedConditions.elementToBeClickable(By.
 * xpath("//span[normalize-space()='Create invoice']")));
 * createInvoiceButton.click();
 * System.out.println("Create new invoice button clicked ");
 * 
 * // 5) Select Customer
 * 
 * WebElement customerDropdown = wait.until(
 * ExpectedConditions.elementToBeClickable(By.xpath(
 * "//input[@id='idsDropdownTypeaheadTextField4']"))); customerDropdown.click();
 * 
 * WebElement customer = wait
 * .until(ExpectedConditions.presenceOfElementLocated(By.xpath(
 * "//span[contains(text(),'Arav')]"))); customer.click();
 * System.out.println("Customer is selected.");
 * 
 * // 6) Close Side Bar if needed WebElement closebar =
 * wait.until(ExpectedConditions.elementToBeClickable(By .xpath(
 * "//div[@class='txp-capability-closeBtn-8lCM2']//button[@aria-label='Close']//*[name()='svg']"
 * ))); closebar.click(); System.out.println("Side bar is closed.");
 * 
 * try { WebElement closebar =
 * wait.until(ExpectedConditions.elementToBeClickable( By.xpath(
 * "/html/body/div[15]/div[2]/div/div/section/div/div[6]/div/div/div/div[2]/button"
 * ))); closebar.click(); System.out.println("Side bar is closed."); } catch
 * (Exception e) { System.out.println("Side bar did not appear."); }
 * 
 * 
 * // 8) Select Item from Dropdown
 * 
 * Thread.sleep(1000); WebElement productCell = wait
 * .until(ExpectedConditions.elementToBeClickable(By.xpath(
 * "https://testqbic.advintek.com.my/login"))); productCell.click();
 * System.out.println("Item dropdown is open.");
 * 
 * 
 * // **Wait for the dropdown to be fully loaded** Thread.sleep(3000);
 * wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath(
 * "//div[contains(@class,'dropdown-list')]")));
 * System.out.println("Item dropdown is fully loaded.");
 * 
 * // **Scroll to the item using JavaScript** Thread.sleep(2000);
 * JavascriptExecutor js = (JavascriptExecutor) driver; WebElement designItem =
 * wait .until(ExpectedConditions.elementToBeClickable(By.xpath(
 * "//span[normalize-space()='Design']")));
 * js.executeScript("arguments[0].scrollIntoView(true);", designItem);
 * System.out.println("Iteam selected ");
 * 
 * 
 * 
 * WebElement customerDropdown =
 * driver.findElement(By.xpath("//input[@id='idsDropdownTypeaheadTextField164']"
 * )); Actions act = new Actions(driver);
 * 
 * act.moveToElement(customerDropdown).perform();
 * 
 * 
 * Thread.sleep(2000); // act.moveToElement(customerDropdown).click().perform();
 * System.out.println("Customer selected ");
 * 
 * 
 * // java script excuter
 * 
 * JavascriptExecutor js = (JavascriptExecutor) driver;
 * js.executeScript("arguments[0];", customerDropdown);
 * customerDropdown.click(); System.out.println("Customer drop down is open");
 * 
 * Thread.sleep(2000); WebElement customer = wait
 * .until(ExpectedConditions.presenceOfElementLocated(By.xpath(
 * "//span[contains(text(),'Ronak')]"))); customer.click();
 * System.out.println("Customer is selected");
 * 
 * // 6) Close Side Bar if needed Thread.sleep(3000); WebElement closebar =
 * wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath(
 * "//div[contains(@class, 'txp-capability-closeBtn')]//button[@aria-label='Close']//*[name()='svg']"
 * ))); closebar.click(); System.out.println("Side bar is closed");
 * 
 * Thread.sleep(3000); WebElement element =
 * driver.findElement(By.xpath("//tbody/tr[1]/td[4]")); ((JavascriptExecutor)
 * driver).executeScript("arguments[0].click();", element);
 * 
 * // driver.findElement(By.xpath("//tbody/tr[1]/td[4]")).click();
 * System.out.println("tr 1 selected");
 * 
 * 
 * 
 * 
 * 
 * // 7) Click line number "1" WebElement clicknumberElement = wait
 * .until(ExpectedConditions.presenceOfElementLocated(By.xpath(
 * "//div[normalize-space()='1']"))); clicknumberElement.click();
 * clicknumberElement.click(); System.out.println("1 is selected in table");
 * 
 * //
 * 
 * try { // 8) Locate and click the cell (first row, 4th column)
 * 
 * 
 * WebElement productCell = wait.until(ExpectedConditions
 * .elementToBeClickable(By.xpath(
 * "//input[@id='idsDropdownTypeaheadTextField12']")));
 * 
 * // Wait for the cell to finish updating Thread.sleep(1000);
 * 
 * 
 * // Locate and click the cell again if needed (some UIs need a second click)
 * WebElement productCell = wait.until(ExpectedConditions
 * .elementToBeClickable(By.xpath(
 * "//input[@id='idsDropdownTypeaheadTextField12']"))); productCell.click();
 * System.out.println("Iteam drop down is open");
 * 
 * // Selecting the item Thread.sleep(4000); WebElement iteamselected = wait
 * .until(ExpectedConditions.elementToBeClickable(By.xpath(
 * "//span[normalize-space()='Concrete']"))); iteamselected.click();
 * 
 * System.out.println("Iteam is selected");
 * 
 * // Review and send button Thread.sleep(4000);
 * driver.findElement(By.xpath("//span[normalize-space()='Review and send']")).
 * click(); System.out.println("Invoice review");
 * 
 * // Send invoice button Thread.sleep(6000); WebElement sendbtn = wait.until(
 * ExpectedConditions.presenceOfElementLocated(By.
 * xpath("//span[normalize-space()='Send invoice']"))); sendbtn.click();
 * System.out.println("Invoice send successfully ");
 * 
 * } catch (Exception e) { e.printStackTrace(); }
 * 
 * }
 * 
 * private static void waitForPageLoad(WebDriver driver) { // TODO
 * Auto-generated method stub
 * 
 * } }
 */