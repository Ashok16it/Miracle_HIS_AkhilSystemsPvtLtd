package pages_Inventory.Z_inventory;

import java.util.List;

import javax.lang.model.element.Element;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import Base.Miracle_HIS.BaseTest;

public class PA23_ModifyBatchDetails {

	public WebDriver driver;
	public PA23_ModifyBatchDetails(WebDriver driver) {
		this.driver=driver;
	}
	
	public void filltheForm() throws InterruptedException {
		By selectItemName=By.xpath("//input[@id='ctl00_ContentPlaceHolder1_ddlItem_Input']");
		driver.findElement(selectItemName).sendKeys("dol");
		List<WebElement> itemOptions=driver.findElements(By.xpath("//li[contains(@class,'rcbItem')]"));
		itemOptions.get(0).click();
		Thread.sleep(1000);
		
		By itemBatchAuditlink=By.xpath("//a[@id='ctl00_ContentPlaceHolder1_HyperLink1']");
		driver.findElement(itemBatchAuditlink).click();
		Thread.sleep(2000);
	}
	
}
