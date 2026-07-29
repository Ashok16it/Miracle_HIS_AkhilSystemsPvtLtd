package pages_Billing.Intimation_Billing_Page;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class A_Intimation_Menu_Page {

	WebDriver driver;
	
	public A_Intimation_Menu_Page(WebDriver driver) {
	   this.driver=driver;	
	}
	
	public void enterThePage() throws InterruptedException {
		Actions action = new Actions(driver);
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
		Thread.sleep(3000);
		WebElement arrowRight = driver.findElement(By.xpath("(//a[contains(text(),'&nbsp;')])[2]"));
		action.moveToElement(arrowRight).perform();

		By nextOfIntimation = By.xpath("//span[contains(normalize-space(),'Registration Update Approval')]");

		wait.until(ExpectedConditions.visibilityOfElementLocated(nextOfIntimation));

		By intimationHeading = By.xpath("//span[text()='Intimation']");
		driver.findElement(intimationHeading).click();
	}
}
