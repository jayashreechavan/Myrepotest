package online_java_pakage;

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Mouseacton3dragdrop {

	public static void main(String[] args) {
		 
			System.setProperty("webdriver.chrome.driver",
					"C:\\Jayashree\\chromedriver-win64 (3)\\chromedriver-win64\\chromedriver.exe");
			WebDriver driver = new ChromeDriver();
			
			driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
			driver.get("https://testautomationpractice.blogspot.com/");
		
			driver.manage().window().maximize();
			Actions act=new Actions(driver);
WebElement source=driver.findElement(By.xpath("//p[normalize-space()='Drag me to my target']"));
WebElement Target=driver.findElement(By.xpath("//div[@id='droppable']"));
act.dragAndDrop(source, Target).perform();
	}
	}
