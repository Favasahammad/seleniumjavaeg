package TODOLIST;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class TODOLISTeg {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//set the path to the ChromeDriver executable.
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\favas\\OneDrive\\Desktop\\AUTOMATION\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
		//create a new instance of the ChromeDriver.
		WebDriver driver = new ChromeDriver();
		//navigate to the automation demo site page using GET method.
		 driver.get("https://webdriveruniversity.com/To-Do-List/index.html");
		 driver.manage().window().maximize();
		// Locate the input field where items are added
		 WebElement inputField = driver.findElement(By.xpath("//*[@id=\"container\"]/input")); 
		// Type in the item and press Enter to add it to the list
		  inputField.sendKeys("items");
		  inputField.sendKeys(Keys.RETURN);//press enter
		  //Locate the delete button next to the list item to be removed
		 WebElement deletebutton = driver.findElement(By.xpath("//*[@id=\"container\"]/ul/li[3]/span/i")); 
		
		  //click the delete button to remove the item
		  deletebutton.click();
		  
	}

}
