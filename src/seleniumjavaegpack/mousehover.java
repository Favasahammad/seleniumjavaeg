package seleniumjavaegpack;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class mousehover {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//set the path to the ChromeDriver executable
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\favas\\OneDrive\\Desktop\\AUTOMATION\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
	     //create a new instance of the ChromeDriver
		 WebDriver driver = new ChromeDriver();
	     /* try {

	     driver.get("https://webdriveruniversity.com/Actions/index.html");

	     driver.manage().window().maximize();

	     // Locate the element to hover over

	     WebElement hoverElement = driver.findElement(By.xpath("//*[@id=\"div-hover\"]/div[1]/button"));

	     // Perform mouse hover action

	     Actions actions = new Actions(driver);

	     actions.moveToElement(hoverElement).perform();

	     // Additional code (optional): Interact with any element that appears after the hover

	     WebElement appearElement = driver.findElement(By.xpath("//*[@id=\"div-hover\"]/div[1]/div/a"));

	     appearElement.click();

	     } finally {

	     // Close the browser

	     //driver.quit();

	     } */
          driver.get("https://webdriveruniversity.com/Actions/index.html#");
         driver.manage().window().maximize();
        WebElement  hoverElement = driver.findElement(By.xpath("//*[@id=\"div-hover\"]/div[1]/button"));
        Actions actions = new Actions(driver);
        actions.moveToElement( hoverElement) .perform();
        WebElement appearElement = driver.findElement(By.xpath("//*[@id=\"div-hover\"]/div[1]/div/a")); 
        appearElement.click();
        } 
		

} 


