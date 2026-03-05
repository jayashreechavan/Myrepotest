package online_java_pakage;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Sample1 {

	public static void main(String[] args) throws InterruptedException {
		System.setProperty("webdriver.chrome.driver",
				"C:\\Jayashree\\chromedriver-win64 (3)\\chromedriver-win64\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		Thread.sleep(200);
		driver.get("https://www.facebook.com/");
		Thread.sleep(200);
		driver.manage().window().maximize();
		Thread.sleep(200);
		driver.navigate().to("https://www.google.com/");
		Thread.sleep(200);
		driver.navigate().refresh();
		Thread.sleep(200);
		driver.navigate().back();
		Thread.sleep(200);
		driver.navigate().forward();
		Thread.sleep(200);
		System.out.println(driver.getCurrentUrl());
		Thread.sleep(200);
		System.out.println(driver.getTitle());

	}

}
