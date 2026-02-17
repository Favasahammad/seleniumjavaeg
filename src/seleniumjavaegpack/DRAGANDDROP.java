
   

package seleniumjavaegpack;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class DRAGANDDROP {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//set the path to the ChromeDriver executable.
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\favas\\OneDrive\\Desktop\\AUTOMATION\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
		//create a new instance of the ChromeDriver.
		 WebDriver driver = new ChromeDriver();
		 try {
		// Open the WebPage
	     driver.get("https://webdriveruniversity.com/Actions/index.html");
	     driver.manage().window().maximize();
	  // Locate the elements to be dragged and the target where it should be dropped
	     WebElement sourceelement = driver.findElement(By.xpath("//*[@id=\"draggable\"]/p/b"));
	     WebElement targetelement = driver.findElement(By.xpath("//*[@id=\"droppable\"]"));
	  // Create an instance of Actions class
	     Actions actions = new Actions (driver);
	  // Perform drag and drop
	     actions.dragAndDrop(sourceelement,targetelement).perform();
	  // Verification (optional)
	     String expectedText = "Dropped!";

	     String actualText = targetelement.getText();

	     if (actualText.equals(expectedText)) 
	     {

	     System.out.println("Drag and drop successful!");

	     } 
	     else 
	     {

	     System.out.println("Drag and drop failed.");
	     }

		 }finally {
	   

	      //Close the driver

	     //driver.quit();
	}
}
}

