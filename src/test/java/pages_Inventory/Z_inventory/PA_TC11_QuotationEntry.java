package pages_Inventory.Z_inventory;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.testng.asserts.SoftAssert;

public class PA_TC11_QuotationEntry {

	public WebDriver driver;
	public PA_TC11_QuotationEntry(WebDriver driver) {
		this.driver=driver;
	}
	
	public void quotationEntryForm() throws InterruptedException {
		Thread.sleep(2000);
		WebElement supplierBox=driver.findElement(By.xpath("//input[@id='ctl00_ContentPlaceHolder1_ddlSupplier_Input']"));
		supplierBox.click();
		Thread.sleep(2000);
		
		List<WebElement> supplierOptions=driver.findElements(By.xpath("//li[contains(@class,'rcbItem')]"));
		supplierOptions.get(3).click();
		Thread.sleep(1000);
		
		WebElement genericNameBox=driver.findElement(By.xpath("//input[@id='ctl00_ContentPlaceHolder1_ddlGeneric_Input']"));
		genericNameBox.click();
		Thread.sleep(3000);	
		List<WebElement> genericOptions=driver.findElements(By.xpath("//li[contains(@class,'rcbItem')]"));
		genericOptions.get(1).click();
		Thread.sleep(1000);
		
		//WebElement itemBox=driver.findElement(By.xpath("//input[@id='ctl00_ContentPlaceHolder1_ddlItem_Input']"));
		//itemBox.click();
		//Thread.sleep(3000);
		
		//List<WebElement> itemOptions=driver.findElements(By.xpath("//li[contains(@class,'rcbItem  rcbTemplate')]"));
		//itemOptions.get(0).click();
		Thread.sleep(1000);
		
		WebElement checkBoxItem=driver.findElement(By.xpath("//input[@id='ctl00_ContentPlaceHolder1_gvItem_ctl02_chkApprove']"));
		checkBoxItem.click();
		Thread.sleep(2000);
		
		WebElement approveBtn=driver.findElement(By.xpath("//input[@id='ctl00_ContentPlaceHolder1_btnApprove']"));
		approveBtn.click();
		Thread.sleep(2000);
		
		//WebElement approvedText=driver.findElement(By.xpath("//div[@id='ctl00_ContentPlaceHolder1_UpdatePanel4']"));
		//String text=approveBtn.getCssValue(null);	
		//System.out.println("Approval Status: "+text);
		//Thread.sleep(1000);
		
	}
	
	public void addNewItem() throws InterruptedException {
		 
		 By manufacturerBox=By.xpath("//input[@id='ddlManufacturer_Input']");
		 driver.findElement(manufacturerBox).click();
		 Thread.sleep(3000);
			List<WebElement> manufactureOptions=driver.findElements(By.xpath("//li[contains(@class,'rcbItem')]"));
			manufactureOptions.get(1).click();
			Thread.sleep(1000);
		 
		 By genericBox= By.xpath("//input[@id='cboItem_ddlGeneric_Input']");
		 driver.findElement(genericBox).click();
		 Thread.sleep(2000);
		 List<WebElement> genericOptions1=driver.findElements(By.xpath("//li[contains(@class,'rcbItem')]"));
			genericOptions1.get(0).click();
			Thread.sleep(1000);
		 
		 By validUptoCal=By.xpath("//a[@id='dtpvalidupto_popupButton']");
		 driver.findElement(validUptoCal).click();
		 Thread.sleep(1000);
		 
		 By increaseArrow=By.xpath("//a[@id='dtpvalidupto_calendar_FNN']");
		 driver.findElement(increaseArrow).click();
		 Thread.sleep(1000);
		 driver.findElement(increaseArrow).click();
		 Thread.sleep(1000);
		 By clickDate=By.xpath("(//a[contains(text(),'1')])[1]");
		 driver.findElement(clickDate).click();
		 
		 By mrpBox=By.xpath("//input[@id='txtMRP']");
		 driver.findElement(mrpBox).sendKeys("400");
		 Thread.sleep(1000);
		 
		 By rateBox=By.xpath("//input[@id='txtCostPrice']");
		 driver.findElement(rateBox).sendKeys("340");
		 Thread.sleep(1000);
		 
		By supplierDrop=By.xpath("//input[@id='ddlSupplier_Input']");
		driver.findElement(supplierDrop).click();
		Thread.sleep(2000);
		
		By supplierCheckBox=By.xpath("(//input[@class='rcbCheckBox'])[1]");
		driver.findElement(supplierCheckBox).click();
		Thread.sleep(1000);
		
		By freeSArrow=By.xpath("//a[@id='ddlFreeScheeme_Arrow']");
		driver.findElement(freeSArrow).click();
		Thread.sleep(1000);
		
		By selectFree=By.xpath("//li[contains(text(),'10+1')]");
		driver.findElement(selectFree).click();
		Thread.sleep(1000);
		
		By itemNBox=By.xpath("//input[@id='cboItem_cboItem_Input']");
		driver.findElement(itemNBox).click();
		Thread.sleep(1000);
		
		WebElement itemOptions1=driver.findElement(By.xpath("//li[contains(@class,'rcbHovered  rcbTemplate')]"));
		itemOptions1.click();
		Thread.sleep(1000);
		By quotationNum=By.xpath("//input[@id='txtQuotno']");
		driver.findElement(quotationNum).sendKeys("345");
		
		
		WebElement saveBtnItem=driver.findElement(By.xpath("//input[@id='btnSave']"));
		saveBtnItem.click();
		Thread.sleep(1000);
		
		By closeBtn=By.xpath("//input[@id='btnClose']");
		driver.findElement(closeBtn).click();
		Thread.sleep(2000);
		//..................Repeat Procedure...................
		WebElement checkBoxItem1=driver.findElement(By.xpath("//input[@id='ctl00_ContentPlaceHolder1_gvItem_ctl02_chkApprove']"));
		checkBoxItem1.click();
		Thread.sleep(2000);
		
		WebElement approveBtn1=driver.findElement(By.xpath("//input[@id='ctl00_ContentPlaceHolder1_btnApprove']"));
		approveBtn1.click();
		Thread.sleep(2000);
		
		WebElement approvedText1=driver.findElement(By.xpath("//span[@id='ctl00_ContentPlaceHolder1_lblMessage']"));
		String text1=approveBtn1.getText();
		System.out.println("Approval Status: "+text1);
		Thread.sleep(1000);
		 
		SoftAssert softAssert1=new SoftAssert();
		softAssert1.assertTrue(text1.contains("Approved"));
	}
}

















