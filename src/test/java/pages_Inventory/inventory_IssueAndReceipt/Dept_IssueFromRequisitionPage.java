package pages_Inventory.inventory_IssueAndReceipt;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.testng.asserts.SoftAssert;

public class Dept_IssueFromRequisitionPage {

	 WebDriver driver;
	  public Dept_IssueFromRequisitionPage(WebDriver driver) {
		  this.driver=driver;
	  }
	  public void fillForm() throws InterruptedException {
	  
	  By filterBtn= By.xpath("//input[@id='ctl00_ContentPlaceHolder1_btnSearch']");
	  //driver.findElement(filterBtn).click();
	  Thread.sleep(2000);
	  
	  By selectItem=By.xpath("//input[@id='ctl00_ContentPlaceHolder1_gvEncounter_ctl00_ctl04_chkCheck']");
	  driver.findElement(selectItem).click();
	  Thread.sleep(3000);
	  	
	  // driver.switchTo().frame("RadWindowForNew");
	   By raiseDeptIssue=By.xpath("//input[@id='ctl00_ContentPlaceHolder1_btnRaiseDep']");
	   driver.findElement(raiseDeptIssue).click();
	   Thread.sleep(2000);
	   
	   By facilityFromBox=By.xpath("//input[@id='ddlFromFacility_Input']");
	   driver.findElement(facilityFromBox).click();
	   Thread.sleep(1000);
	   
	   
	   By raiseDeptIss2=By.xpath("//input[@id='btnSaveData']");
	   driver.findElement(raiseDeptIss2).click();
	   Thread.sleep(1000);
	   
	   String savetext=driver.findElement(By.xpath("//span[@id='lblMessage']")).getText();
	   System.out.println("Dept. Issue From Requisition Status: "+savetext);
	   
	   SoftAssert softAssert= new SoftAssert();
	   softAssert.assertTrue(savetext.contains("Saved"));
	  
	
}}
