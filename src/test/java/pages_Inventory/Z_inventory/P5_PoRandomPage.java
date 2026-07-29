package pages_Inventory.Z_inventory;

import java.time.Duration;
import java.util.List;
import java.util.Random;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class P5_PoRandomPage {

	public WebDriver driver;
	public P5_PoRandomPage(WebDriver driver) {
		this.driver=driver;
	}
	public void purchaseOrderForm() throws InterruptedException {
		By supplierBox=By.xpath("//input[@id='ctl00_ContentPlaceHolder1_ddlSupplier_Input']");
		By supplierOptions=By.xpath("//li[contains(@class,'rcbItem  rcbTemplate')]");
		By addBtn=By.xpath("//input[@id='ctl00_ContentPlaceHolder1_btnAddNewItem']");
		// Selecting Random Supplier	
		driver.findElement(supplierBox).click();
		Thread.sleep(2000);
		List<WebElement> suplrOptions=driver.findElements(supplierOptions);
	
		Random random = new Random();
		int randomNum = random.nextInt(6) + 1;
		suplrOptions.get(randomNum).click();
		Thread.sleep(3000);
		
		WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(15));
		wait.until(ExpectedConditions.elementToBeClickable(driver.findElement(addBtn)));
		driver.findElement(addBtn).click();
		Thread.sleep(4000);	
		
	}
}
