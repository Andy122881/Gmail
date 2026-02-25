package LearningSelenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class LaunchGmail {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		System.setProperty("webdriver.chrome.driver", "C:\\Users\\Andy\\chromedriver-win64\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.gmail.com");
		
		WebElement UserName = driver.findElement(By.xpath("//input[@type='email']"));
		UserName.clear();
		UserName.sendKeys("Andy1228");
		
		 try {
	            Thread.sleep(1000); // 1000 milliseconds = 1 seconds
	        } catch (InterruptedException e) {
	            e.printStackTrace();
	        }
		 
		 WebElement button = driver.findElement(By.xpath("//button[@type='button']"));
		 button.click();

		 
		 
		 System.out.println("Action performed successfully.");
		 
		driver.quit();
		
		
		
	}

}
