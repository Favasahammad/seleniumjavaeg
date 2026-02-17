package RESIZABLE;

import org.openqa.selenium.By;
import org.openqa.selenium.Point;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class resizableEG {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub

		
	//set the path to the ChromeDriver executable.
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\favas\\OneDrive\\Desktop\\AUTOMATION\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
	//create a new instance of the ChromeDriver.


	WebDriver driver = new ChromeDriver();
	//navigate to the automation demo site page using GET method.
	driver.get("https://jqueryui.com/resizable/");
	
	driver.manage().window().maximize();
	
	Thread.sleep(3500);
	// locate the iFrame
	WebElement ele = driver.findElement(By.xpath("//*[@id=\"content\"]/iframe"));
	driver.switchTo().frame(ele);
	//locate the resiZable element
	WebElement from = driver.findElement(By.xpath("//*[@id=\"resizable\"]/div[3]"));
	
	Point point=from.getLocation();

	int x=point.getX();

	int y=point.getY();

	System.out.println(x);

	System.out.println(y);
	Actions action=new Actions(driver);

	action.dragAndDropBy(from,200,100).perform();

     }
       }