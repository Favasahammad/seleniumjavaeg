package loginpageDEMO;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class DEMOpagetologin {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\favas\\OneDrive\\Desktop\\AUTOMATION\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
        WebDriver driver = new ChromeDriver();
         driver.get("https://webdriveruniversity.com/Login-Portal/index.html");
         driver.manage().window().maximize();
         WebElement Uname = driver.findElement(By.xpath("//*[@id=\"text\"]"));
         Uname.sendKeys("Favas");
        WebElement pwd = driver.findElement(By.xpath("//*[@id=\"password\"]"));
         pwd.sendKeys("login");
         	
         WebElement login = driver.findElement(By.xpath("//*[@id=\"login-button\"]"));
         login.click();
        // driver.close();
}
}