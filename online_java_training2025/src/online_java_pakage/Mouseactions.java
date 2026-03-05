package online_java_pakage;

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Mouseactions {

	public static void main(String[] args) {
		System.setProperty("webdriver.chrome.driver",
				"C:\\Jayashree\\chromedriver-win64 (3)\\chromedriver-win64\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		
		driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
		driver.get("https://testautomationpractice.blogspot.com/");
	
		driver.manage().window().maximize();
		Actions act=new Actions(driver);
	WebElement options=	driver.findElement(By.xpath("//*[@class='dropbtn']"));
	WebElement laptop= driver.findElement(By.xpath("//a[normalize-space()='Laptops']"));
	
	
	act.moveToElement(options).moveToElement(laptop).build().perform();
}

}
