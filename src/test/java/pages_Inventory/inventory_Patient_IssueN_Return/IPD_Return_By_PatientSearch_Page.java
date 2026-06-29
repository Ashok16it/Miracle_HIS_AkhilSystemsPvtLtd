package pages_Inventory.inventory_Patient_IssueN_Return;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class IPD_Return_By_PatientSearch_Page {

	WebDriver driver;
	public IPD_Return_By_PatientSearch_Page(WebDriver driver) {
		this.driver=driver;
	}
	public void throughPatientSearch() throws InterruptedException {
		By patient=By.xpath("//input[@id='ctl00_ContentPlaceHolder1_btnOpenPatientWnd']");
		driver.findElement(patient).click();
		Thread.sleep(4000);
	//>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>
		
		List<WebElement> selectPatient=driver.findElements(By.xpath("//a[contains(text(),'Select')]"));
		selectPatient.get(1).click();
		
	}
	
}
