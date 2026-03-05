package online_java_pakage;

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Mouseaction2doubleclick {

	public static void main(String[] args) {
		System.setProperty("webdriver.chrome.driver",
				"C:\\Jayashree\\chromedriver-win64 (3)\\chromedriver-win64\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		
		driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
		driver.get("https://testautomationpractice.blogspot.com/");
	
		driver.manage().window().maximize();
		Actions act=new Actions(driver);
	WebElement box1=driver.findElement(By.xpath("//input[@id='field1']"));
	WebElement box2=driver.findElement(By.xpath("//input[@id='field2']"));
	WebElement button=driver.findElement(By.xpath("//button[normalize-space()='Copy Text']"));
	box1.clear();
	box1.sendKeys("jaya");
	act.doubleClick(button).perform();
	if(box2.getText().equals("jaya")) {
		System.out.println("text copied");
	}else
		System.out.println("text not copied");
	}


}
