package seleniumjavaegpack;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class CONTACTUS {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
// TODO Auto-generated method stub
		
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\favas\\OneDrive\\Desktop\\AUTOMATION\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
        WebDriver driver = new ChromeDriver();

        driver.get("https://webdriveruniversity.com/Contact-Us/contactus.html");
        driver.manage().window().maximize();
        WebElement FirstName = driver.findElement(By.xpath("//*[@id=\"contact_form\"]/input[1]"));
        FirstName.sendKeys("favas");
        WebElement Lastname = driver.findElement(By.xpath("//*[@id=\"contact_form\"]/input[2]"));
        Lastname.sendKeys("ahammad");
        WebElement Email =driver.findElement(By.xpath("//*[@id=\"contact_form\"]/input[3]"));
         Email.sendKeys("favasahammad2244@gmail.com");
         WebElement message =driver.findElement(By.xpath("//*[@id=\"contact_form\"]/textarea"));
        message.sendKeys("goodluck");
        WebElement submit = driver.findElement(By.xpath("//*[@id=\"form_buttons\"]/input[2]"));
	    submit.click();
        WebElement reset =driver.findElement(By.xpath("//*[@id=\"form_buttons\"]/input[1]")) ;
       // reset.click();
	}

}
