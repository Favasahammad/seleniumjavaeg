package FILEUPLOAD;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class upload {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//set the path to the ChromeDriver executable.
		System.setProperty("webdriver.chrome.driver","C:\\Users\\favas\\OneDrive\\Desktop\\AUTOMATION\\chromedriver-win64\\chromedriver-win64\\\\chromedriver.exe");
		//create a new instance of the ChromeDriver.
		WebDriver driver = new ChromeDriver();
		//navigate to the automation demo site page using GET method.
		driver.get("https://webdriveruniversity.com/File-Upload/index.html?filename=download.jpg");
		// maximize the window
		driver.manage().window().maximize();
		WebElement choosefile = driver.findElement(By.xpath("//*[@id=\"myFile\"]"));
		//choosefile path
		choosefile.sendKeys("C:\\Users\\favas\\OneDrive\\Pictures\\Screenshots");
		try

		{

		Thread.sleep(5000);

		}

		catch(InterruptedException e)

		{

		e.printStackTrace();

		}
		WebElement submit =driver .findElement(By.xpath("//*[@id=\"submit-button\"]"));
		submit.click();
	}

}

						