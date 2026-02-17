package seleniumjavaegpack;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class CLICKANDHOLD {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//set the path to the ChromeDriver executable.

		System.setProperty("webdriver.chrome.driver", "C:\\Users\\favas\\OneDrive\\Desktop\\AUTOMATION\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");

		//create a new instance of the ChromeDriver.

		WebDriver driver = new ChromeDriver();

		driver.get("https://webdriveruniversity.com/Actions/index.html");

		driver.manage().window().maximize();

		// Locate the element you want to click and hold

		WebElement element = driver.findElement(By.xpath("//*[@id=\"click-box\"]")); // Replace with the locator of your target element

		// Create an instance of Actions class

		Actions actions = new Actions(driver);

		// Perform click and hold action

		actions.clickAndHold(element).perform();

		// Release the click if needed

		actions.release().perform();

		// Close the browser

		// driver.quit();
		
	}

}
