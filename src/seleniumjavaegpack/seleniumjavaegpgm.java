package seleniumjavaegpack;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class seleniumjavaegpgm {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\favas\\OneDrive\\Desktop\\AUTOMATION\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
        WebDriver driver = new ChromeDriver();

        driver.get("https://www.facebook.com/");

        driver.manage().window().maximize();
        WebElement Uname = driver.findElement(By.xpath("//*[@id=\"email\"]"));
        Uname.sendKeys("9946469480");
        WebElement pwd = driver.findElement(By.xpath("//*[@id=\"pass\"]"));
        pwd.sendKeys("jannath@2025");
        WebElement login = driver.findElement(By.xpath("//*[@id=\"loginbutton\"]"));
        login.click();
	}

}
