package pages_Inventory.inventory_Patient_IssueN_Return;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class IPD_Issue_To_CreatePrescription_For_Ward_Page {

	WebDriver driver;
	
	public IPD_Issue_To_CreatePrescription_For_Ward_Page(WebDriver driver) {
		this.driver=driver;
	}
	public void get_Prescription_For_IP() throws InterruptedException {
		Thread.sleep(4000);
		By wardDetails=By.xpath("//span[contains(text(),'Ward Details')]");
		driver.findElement(wardDetails).click();
		Thread.sleep(2000);
		By selectPatient=By.id("ctl00_ContentPlaceHolder1_gvWardDtl_ctl00_ctl12_lblPatientName");
		driver.findElement(selectPatient).click();
		Thread.sleep(1000);
		
		By drugOrder=By.xpath("//span[text()='Drug Order']");
		driver.findElement(drugOrder).click();
		Thread.sleep(2000);
		
		driver.switchTo().frame("RadWindow1");
		By selectStore=By.xpath("//select[@id='ctl00_ContentPlaceHolder1_ddlStore']");
		driver.findElement(selectStore).click();
		Thread.sleep(1000);
		
		Select select=new Select(driver.findElement(selectStore));
		select.selectByVisibleText("Medical Store");
		Thread.sleep(1000);
		driver.findElement(selectStore).sendKeys(Keys.ENTER);
		Thread.sleep(3000);
		
		By brandBox=By.xpath("//input[@id='ctl00_ContentPlaceHolder1_ddlBrand_Input']");
		driver.findElement(brandBox).sendKeys("DOLO");
		Thread.sleep(3000);
		List<WebElement> brandName=driver.findElements(By.xpath("//li[contains(@class,'rcbItem')]"));
		WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(10));
		wait.until(ExpectedConditions.visibilityOfAllElements(brandName));
		brandName.get(1).click();
		//WebElement brandName=driver.findElement(By.xpath("//td[contains(text(),'DOLO 250MG/5ML SYRUP 1X60ML MICRO LABS LTD...-10332.5')]"));
		//brandName.click();
		Thread.sleep(2000);
		
		Alert alert=driver.switchTo().alert();
		alert.accept();
		Thread.sleep(4000);
		
		By quantityBox=By.id("ctl00_ContentPlaceHolder1_txtDose");

		WebElement qty=wait.until(ExpectedConditions.elementToBeClickable(driver.findElement(quantityBox)));
		qty.clear();
        qty.sendKeys("3");
		wait.until(ExpectedConditions.attributeToBe(quantityBox,"value","3"));
		qty.sendKeys(Keys.TAB);
		Thread.sleep(1000);
		//driver.findElement(quantityBox).sendKeys("30");
		//driver.findElement(quantityBox).sendKeys(Keys.ENTER);
		
		By unitBox=By.id("ctl00_ContentPlaceHolder1_ddlUnit_Input");
		driver.findElement(unitBox).click();
		Thread.sleep(1000);
		driver.findElement(unitBox).click();
		Thread.sleep(1000);
		

		WebElement selectUnit=driver.findElement(By.xpath("//li[normalize-space(.)='Ampule']"));
		selectUnit.click();
		Thread.sleep(1000);
		
		By frequency=By.id("ctl00_ContentPlaceHolder1_ddlFrequencyId_Input");
		driver.findElement(frequency).click();
		Thread.sleep(1000);
		
		By selectFrequency=By.xpath("//li[contains(text(),'0-0-1')]");
		driver.findElement(selectFrequency).click();
		Thread.sleep(3000);
		
		By duration=By.xpath("//input[@id='ctl00_ContentPlaceHolder1_txtDuration']");
		
		WebElement duratn=wait.until(ExpectedConditions.elementToBeClickable(driver.findElement(duration)));
		duratn.clear();
        duratn.sendKeys("10");
		wait.until(ExpectedConditions.attributeToBe(duratn,"value","10"));
		Thread.sleep(1000);	
		
		
		
		//driver.findElement(duration).click();
		//Thread.sleep(500);
		//driver.findElement(duration).sendKeys("10");
		//Thread.sleep(1000);
		//driver.findElement(duration).sendKeys(Keys.ENTER);
		//Thread.sleep(1000);
		
		By route=By.id("ctl00_ContentPlaceHolder1_ddlRoute_Input");
		driver.findElement(route).click();
		Thread.sleep(1000);
		driver.findElement(route).click();
		Thread.sleep(1000);
		//List<WebElement> routes=driver.findElements(By.xpath("//li[contains(@class,'rcbItem')]"));
		//routes.get(0).click();
		By selectRoute=By.xpath("//li[contains(normalize-space(.),'Intracorporus Cavernosum')]");
		driver.findElement(selectRoute).click();
		Thread.sleep(2000);
		
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("window.scrollBy(0,300);");
		
		By addToList=By.id("ctl00_ContentPlaceHolder1_btnAddItem");
		driver.findElement(addToList).click();
		Thread.sleep(4000);
	
		js.executeScript("window.scrollBy(0, -300);");
		
		Thread.sleep(2000);
		By saveBtn=By.id("ctl00_ContentPlaceHolder1_btnSave");
		driver.findElement(saveBtn).click();
		Thread.sleep(5000);		
	}	
}
