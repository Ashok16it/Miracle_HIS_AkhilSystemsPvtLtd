package pages_Inventory.Z_inventory;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;

public class P1_LoginPage {

	WebDriver driver;

	public P1_LoginPage(WebDriver driver) {

		this.driver = driver;
	}

	// Locators of Login Page.
	By username = By.xpath("//input[@id='txtUserID']");
	By password = By.xpath("//input[@id='txtPassword']");
	//By loginBtn = By.xpath("//input[@id='btnLogin']");
	By loginBtn = By.xpath("//input[@id='btnvalid']");


	// Login Methods

	public void login(String user, String pass) throws InterruptedException {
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
	}

}