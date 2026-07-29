package pages_Inventory.Z_inventory;

import java.time.Duration;
import java.util.List;
import java.util.Random;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class P6_POItemDetails {

	WebDriver driver;

	public P6_POItemDetails(WebDriver driver) {
		this.driver = driver;
	}
	public void itemDetailedForm() throws InterruptedException {
		By itemName = By.xpath("(//input[@type='text' and contains(@name,'cboItem$cboItem')])[1]");
		By itemSelect = By.xpath("//*[contains(text(),' DOLO, 1250MG+0.25MCG+45MG, TABL, ABBO')]");
		driver.switchTo().frame("RadWindowForNew");
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
		WebElement searchBox = wait
				.until(ExpectedConditions.elementToBeClickable(By.xpath("//input[contains(@name,'cboItem$cboItem')]")));
		searchBox.clear();
		Thread.sleep(1000);
		searchBox.sendKeys("dolo");
		Thread.sleep(6000);	

		// Actions action = new Actions(driver);
		// action.moveToElement(driver.findElement(itemSelect));

		Thread.sleep(1000);
		By searchOptionsLink = By.xpath("//li[contains(@class,'rcbItem  rcbTemplate')]");
		List<WebElement> sOptions = driver.findElements(searchOptionsLink);
		Random random = new Random();
		int randomNum = random.nextInt(6) + 1;
		sOptions.get(randomNum).click();
		Thread.sleep(2000);
		
		
		By quantityy=By.xpath("(//input[contains(@id,'txtQty')])[1]");
		driver.findElement(quantityy).sendKeys("100");
		Thread.sleep(2000);
		
		By freeQuant=By.xpath("//input[@id='txtQtyFree']");
		driver.findElement(freeQuant).clear();
		Thread.sleep(1000);
		driver.findElement(freeQuant).sendKeys("2");
		Thread.sleep(2000);
		
		By rateBox=By.xpath("//input[@id='txtRate']");
		driver.findElement(rateBox).clear();
		driver.findElement(rateBox).sendKeys("100");
		Thread.sleep(2000);
	
		
		By mrpBox=By.xpath("//input[@id='txtMRP']");
		driver.findElement(mrpBox).clear();
		Thread.sleep(1000);
		driver.findElement(mrpBox).sendKeys("180");

		Thread.sleep(2000);		
		By unitBox=By.xpath("//input[@id='ddlItemUnit_Input']");
		driver.findElement(unitBox).click();
		Thread.sleep(1000);
		driver.findElement(unitBox).sendKeys("20");
		
		Thread.sleep(2000);
		By addToLists = By.xpath("//input[@id='btnAddToLists']");
		driver.findElement(addToLists).click();
		Thread.sleep(4000);
		// WebElement
		// print=driver.findElement(By.xpath("//*[@id='ctl00_ContentPlaceHolder1_btnPrint']"));
		// print.click();
		// WebElement
		// npPrint=driver.findElement(By.xpath("//input[@id='ctl00_ContentPlaceHolder1_btnNo']"));
		By saveBtn = By.xpath("(//input[@id='btnSave'])[1]");
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("arguments[0].click();", driver.findElement(saveBtn));
		Thread.sleep(2000);
		driver.switchTo().defaultContent();
		
		Thread.sleep(3000);
		By save2Btn = By.xpath("//input[contains(@value,'Save')]");
		driver.findElement(save2Btn).click();
		Alert alert2=driver.switchTo().alert();		
		alert2.accept();
	}

}
