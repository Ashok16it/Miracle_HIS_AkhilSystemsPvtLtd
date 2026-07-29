package pages_Inventory.Z_inventory;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class PA11_DepartmentReturnPage {

	public WebDriver driver;
	public PA11_DepartmentReturnPage(WebDriver driver) {	
		this.driver=driver;
	}	
	
	By returnNumBox=By.xpath("//input[@id='ctl00_ContentPlaceHolder1_txtDocNo']");
	By remarkBox=By.xpath("//textarea[@id='ctl00_ContentPlaceHolder1_txtRemark']");
	By saveBtn=By.xpath("//input[@id='ctl00_ContentPlaceHolder1_btnSaveData']");
	By updateLink=By.xpath("//a[@id='ctl00_ContentPlaceHolder1_gvService_ctl00_ctl04_btnaEdit']");
	By quantityBox=By.xpath("//input[@id='ctl00_ContentPlaceHolder1_gvService_ctl00_ctl04_txtQty']");
	By stockItemWise=By.xpath("//input[contains(@name,'ctl00$ContentPlaceHolder1$gvService$ctl00$ctl04$ctl00')]");
	
//*********************************************************************************************************
	By addnewItemsBtn=By.xpath("//input[@id='ctl00_ContentPlaceHolder1_btnAddNewItem']");
	By genericBox=By.xpath("//input[@id='ddlGeneric_Input']");
	
	public void fillDeparmentReturnForm() throws InterruptedException {
		
		By departmentToBox=By.xpath("//input[@id='ctl00_ContentPlaceHolder1_ddlDepartmentto_Input']");
		driver.findElement(departmentToBox).click();
		Thread.sleep(1000);
		
		List<WebElement> departments = driver.findElements(By.xpath("//li[contains(@class,'rcbItem')]"));
		departments.get(2).click(); // Clicks the 3rd element
		Thread.sleep(1000);
		
		driver.findElement(returnNumBox).sendKeys("1234");
		Thread.sleep(1000);
		
		driver.findElement(remarkBox).sendKeys("Items are being Returned By Ashok Kr.");
		Thread.sleep(1000);
		
		driver.findElement(updateLink).click();
		Thread.sleep(1000);
		
		WebElement netAmount=driver.findElement(By.xpath("//input[@id='ctl00_ContentPlaceHolder1_txtNetAmount']"));
		netAmount.sendKeys("120");
		
		driver.findElement(quantityBox).sendKeys("123");
		Thread.sleep(1000);
		
		driver.findElement(stockItemWise).sendKeys("1234");
		Thread.sleep(1000);
		
		driver.findElement(saveBtn).click();
		Thread.sleep(2000);
		
		//>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>
		By brandBox=By.xpath("//input[@id='ddlBrand_Input']");
		By departmentStockQuantity=By.xpath("//input[@id='gvService_ctl02_txtStockQty']");
		By quantityInput=By.xpath("//input[@id='gvService_ctl02_txtQty']");
		
		List<WebElement> genericsOptions=driver.findElements(By.xpath("//li[contains(@class,'rcbItem')]"));
		genericsOptions.get(2).click();
		Thread.sleep(1000);
		
		
		driver.findElement(brandBox).sendKeys("Brand_A");
		driver.findElement(brandBox).sendKeys(Keys.ENTER);
		Thread.sleep(1000);
		
		driver.findElement(departmentStockQuantity).sendKeys("2000");
		Thread.sleep(1000);
		
		driver.findElement(quantityInput).sendKeys("350");
	}
	
}
