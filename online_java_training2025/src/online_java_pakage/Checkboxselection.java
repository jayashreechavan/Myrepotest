package online_java_pakage;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Checkboxselection {

	private static int i;

	public static void main(String[] args) throws Throwable {
		System.setProperty("webdriver.chrome.driver",
				"C:\\Jayashree\\chromedriver-win64 (3)\\chromedriver-win64\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		Thread.sleep(200);
		driver.get("https://testautomationpractice.blogspot.com/");
		Thread.sleep(200);
		driver.manage().window().maximize();
		// for single check box
		//driver.findElement(By.xpath("//*[@id='monday']")).click();
		// for all check box
		List<WebElement> alldays = driver.findElements(By.xpath("//input[@type='checkbox' and contains(@id,'day')]"));
		System.out.println("total number of checkbox in days are:" + alldays.size());
		Thread.sleep(2000);
		for (int i = 0; i < alldays.size(); i++) {
			alldays.get(i).click();
			
			/*//for last 2 check box selection
			int allch=alldays.size();
			for(i=allch-2;i<allcheckboxes;i++) {
			alldays.get(i).click();
			
			//for first two check box selections
			for(int i=0;i<allch;i++) {
				if(i<2) {
					alldays.get(i).click();*/
				}
				}
			
			}
	
		

	

