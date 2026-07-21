package pages_Ward_Management.A_Login_Ward;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class A_Login_WardManagement_Page {

	WebDriver driver;
	public A_Login_WardManagement_Page(WebDriver driver) {
		this.driver=driver;
	}

	By username = By.xpath("//input[@id='txtUserID']");
	By password = By.xpath("//input[@id='txtPassword']");
	//By loginBtn = By.xpath("//input[@id='btnLogin']");
	By loginBtn=By.xpath("//input[@id='btnvalid']");
	
	By menuBtn = By.xpath("//span[contains(@class,'rspPaneTabText')]");
	By wardManagement=By.xpath("//span[contains(normalize-space(),'Ward Management')]");
		
	WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(15));
	
	public void login_wardManagement(String user, String pass) throws InterruptedException {
		driver.findElement(username).click();
		driver.findElement(username).sendKeys(user);
		Thread.sleep(1000);

		driver.findElement(password).click();
		driver.findElement(password).sendKeys(pass);
		Thread.sleep(1000);
		
		driver.findElement(password).sendKeys(Keys.ENTER);
		Thread.sleep(2000);

		JavascriptExecutor jsL = (JavascriptExecutor) driver;
		jsL.executeScript("window.scrollBy(0,300)");
		Thread.sleep(1000);
		driver.findElement(loginBtn).click();
	//.................................Select Ward Management..........................................
		
			driver.findElement(menuBtn).click();
			Thread.sleep(500);
		    wait.until(ExpectedConditions.elementToBeClickable(driver.findElement(wardManagement)));
			driver.findElement(wardManagement).click();
			Thread.sleep(500);	
	}
	
	public void login_Management_From_Menu() throws InterruptedException{
		driver.findElement(menuBtn).click();
		Thread.sleep(500);
	    wait.until(ExpectedConditions.elementToBeClickable(driver.findElement(wardManagement)));
		driver.findElement(wardManagement).click();
		Thread.sleep(500);	
	}
	
	
	
}
