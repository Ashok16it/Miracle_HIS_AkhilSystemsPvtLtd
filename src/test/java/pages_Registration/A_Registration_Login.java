package pages_Registration;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import Base.Miracle_HIS.BaseTest;

public class A_Registration_Login {

	WebDriver driver;
	
	public A_Registration_Login(WebDriver driver) {	
		this.driver = driver;
	}
	
	By username = By.xpath("//input[@id='txtUserID']");
	By password = By.xpath("//input[@id='txtPassword']");
	// By loginBtn = By.xpath("//input[@id='btnLogin']");
	By loginBtn = By.xpath("//input[@id='btnvalid']");

	By menuBtn = By.xpath("//span[contains(@class,'rspPaneTabText')]");
	By registrationOptoion = By.xpath("//a[contains(normalize-space(),'Registration')]");

	WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

	public void login_Registration(String user, String pass) throws InterruptedException {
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
		// .................................Select
		// Registration.........................................
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
		wait.until(ExpectedConditions.elementToBeClickable(menuBtn));
		
		Thread.sleep(1000);
		driver.findElement(menuBtn).click();
		Thread.sleep(500);
		wait.until(ExpectedConditions.elementToBeClickable(driver.findElement(registrationOptoion)));
		driver.findElement(registrationOptoion).click();
		Thread.sleep(500);
	}

}
