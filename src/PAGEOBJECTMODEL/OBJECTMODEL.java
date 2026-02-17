package PAGEOBJECTMODEL;

import java.awt.Button;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class OBJECTMODEL {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//set the path to the ChromeDriver executable.
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\favas\\OneDrive\\Desktop\\AUTOMATION\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
		//create a new instance of the ChromeDriver.
		WebDriver driver = new ChromeDriver();
		//navigate to the automation demo site page using GET method.
		driver.get("https://webdriveruniversity.com/Page-Object-Model/index.html");
		
		driver.manage().window().maximize();
		//locate the element you want to click
		WebElement element = driver.findElement(By.xpath("//*[@id=\"carousel-example-generic\"]/a[2]/span"));
		  
		
	   element.click();
		
	}

}
