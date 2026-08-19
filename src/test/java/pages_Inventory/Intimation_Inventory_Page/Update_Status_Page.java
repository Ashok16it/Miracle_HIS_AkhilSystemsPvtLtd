package pages_Inventory.Intimation_Inventory_Page;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Update_Status_Page {

	WebDriver driver;

	public Update_Status_Page(WebDriver driver) {
		this.driver = driver;	
	}

	By intimationHeading = By.xpath("//span[text()='Intimation']");

	public void pharmacy_Clearance() throws InterruptedException {
		Thread.sleep(2000);
		driver.findElement(intimationHeading).click();
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
		List<WebElement> patientListForPharmacyClearance = driver
				.findElements(By.xpath("//input[contains(@id,'_btnCategory')]"));
		wait.until(ExpectedConditions.visibilityOfAllElements(patientListForPharmacyClearance));
		Thread.sleep(1000);
		int sizeOfList = patientListForPharmacyClearance.size();
		System.out.println("Total Number Of Patient Wiating for Pharmacy Clearance is : " + sizeOfList);

		for (int i = 0; i <= sizeOfList; i++) {
			List<WebElement> patientListForPharmacyClearance2 = driver
					.findElements(By.xpath("//input[contains(@id,'_btnCategory')]"));
			patientListForPharmacyClearance2.get(0).click();
			Thread.sleep(2000);

			By pharmacyClearance = By.xpath("//span[text()='Pharmacy Clearance']");
			driver.findElement(pharmacyClearance).click();
			Thread.sleep(3000);

		}
	System.out.println("Thank You So Much: Ashok kr.");	
		
	}

}
	