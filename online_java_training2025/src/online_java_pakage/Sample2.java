package online_java_pakage;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Sample2 {

	public static void main(String[] args) throws Exception {
		System.setProperty("webdriver.chrome.driver",
				"C:\\Jayashree\\chromedriver-win64 (3)\\chromedriver-win64\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		Thread.sleep(200);
		driver.get("https://www.facebook.com/");
		Thread.sleep(200);
		driver.manage().window().maximize();
		driver.findElement(By.xpath("//*[text()='Create new account']")).click();
		List<WebElement> radios = driver.findElements(By.xpath("//label[@class=\"_58mt\"]"));
		System.out.println("total radio buttons" + radios.size());
		String expresult = "female";
		for (int i = 0; i < radios.size(); i++) {
			if (radios.get(i).getText().equalsIgnoreCase(expresult)) {
				radios.get(i).click();
			}
		}

	}
}
