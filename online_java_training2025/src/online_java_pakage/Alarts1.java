package online_java_pakage;

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Alarts1 {

	public static void main(String[] args) throws InterruptedException {
		System.setProperty("webdriver.chrome.driver",
				"C:\\Jayashree\\chromedriver-win64 (3)\\chromedriver-win64\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		
		driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
		driver.get("https://testautomationpractice.blogspot.com/");
	
		driver.manage().window().maximize();
		driver.findElement(By.xpath("//*[@id='alertBtn']")).click();
		Thread.sleep(3000);
		driver.switchTo().alert().accept();
		
		
		driver.findElement(By.xpath("//*[@id='confirmBtn']")).click();
		Thread.sleep(3000);
		driver.switchTo().alert().dismiss();
		
		
		driver.findElement(By.xpath("//*[@id='promptBtn']")).click();
		
		Alert myalert=driver.switchTo().alert();
		myalert.sendKeys("jaya");
		Thread.sleep(3000);
		
		myalert.accept();
	}

}
