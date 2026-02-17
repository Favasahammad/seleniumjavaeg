package Actionprgm;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Alertanddoublelclick {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\favas\\OneDrive\\Desktop\\AUTOMATION\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");

	     //create a new instance of the ChromeDriver.
		 WebDriver driver = new ChromeDriver();
		 //navigate to the automation demo site 
       driver.get("https://webdriveruniversity.com/Actions/index.html");
       driver.manage().window().maximize();
  
       WebElement db1=driver.findElement(By.xpath("//*[@id=\"double-click\"]/h2"));


       Actions ac= new Actions(driver);


       ac.doubleClick(db1).perform();
	}

}
