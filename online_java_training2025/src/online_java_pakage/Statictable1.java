package online_java_pakage;

import java.time.Duration;
import java.util.List;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Statictable1 {

	public static void main(String[] args) throws Exception {
		System.setProperty("webdriver.chrome.driver",
				"C:\\Jayashree\\chromedriver-win64 (3)\\chromedriver-win64\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		
		driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
		driver.get("https://testautomationpractice.blogspot.com/");
		Thread.sleep(1000);
		driver.manage().window().maximize();
		//to featch no of rows  from the table
		int rows=driver.findElements(By.xpath("//*[@name='BookTable']/tbody/tr")).size();
		System.out.println("total number of rows in a table is:" +rows );
		
		// total number of columns in the table.
		int col=driver.findElements(By.xpath("//*[@name='BookTable']//th")).size();
		System.out.println("total number of col in a table is:" +col );
		
		// fetch particular data from table
		Thread.sleep(1000);
		String value=driver.findElement(By.xpath("//*[@name='BookTable']//tr[3]//td[2]")).getText();
		System.out.println(value);
		
		//retrieve all the data from the table
		Thread.sleep(1000);
		for(int r=1;r<=rows;r++) 
		{
			for(int c=1;c<=col;c++) 
			{
				String alldata=driver.findElement(By.xpath("//*[@name='BookTable']//tr["+r+"]//td["+c+"]")).getText();
				System.out.println(alldata);
			}
			System.out.println();
		}
		
	}

	}


