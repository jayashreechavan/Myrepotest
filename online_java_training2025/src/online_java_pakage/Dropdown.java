package online_java_pakage;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Dropdown {

	public static void main(String[] args) throws Throwable {
		System.setProperty("webdriver.chrome.driver","C:\\Jayashree\\chromedriver-win64 (3)\\chromedriver-win64\\chromedriver.exe");
WebDriver driver=new ChromeDriver();
driver.get("https://www.facebook.com/");
driver.manage().window().maximize();
driver.findElement(By.xpath("//*[text()='Create new account']")).click();
Thread.sleep(2000);
List<WebElement> Birthmonth= driver.findElements(By.xpath("//*[@id='month']/option"));
System.out.println("total number of months in drop down are:" + Birthmonth.size());
String expresult = "Feb";
for (int i = 0; i < Birthmonth.size(); i++) {
	if (Birthmonth.get(i).getText().equalsIgnoreCase(expresult)) {
		Birthmonth.get(i).click();
	}
	}

	}
}
