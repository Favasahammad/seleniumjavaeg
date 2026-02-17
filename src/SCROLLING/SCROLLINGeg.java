package SCROLLING;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
   



public class SCROLLINGeg {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//set the path to the ChromeDriver executable.
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\favas\\OneDrive\\Desktop\\AUTOMATION\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
		//create a new instance of the ChromeDriver.
		WebDriver driver = new ChromeDriver();
		//navigate to the automation demo site page using GET method.
		driver.get("https://webdriveruniversity.com/Scrolling/index.html");
	
		driver.manage().window().maximize();
		// Create an instance of JavascriptExecutor
		JavascriptExecutor js = (JavascriptExecutor) driver;
		// Find the specific element to scroll to
		WebElement Element = driver.findElement(By.xpath("//*[@id=\"zone1\"]"));
		// Scroll the page until the element is in view
		js.executeScript("arguments[0].scrollIntoView(true)", Element);
		/*

		// Add another short delay (optional) to see the effect

		try {

		Thread.sleep(2000);

		} catch (InterruptedException e) {

		e.printStackTrace();

		}

		*/
		}
	}


