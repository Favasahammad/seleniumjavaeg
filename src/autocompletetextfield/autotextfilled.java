package autocompletetextfield;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class autotextfilled {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//set the path to the ChromeDriver executable.
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\favas\\OneDrive\\Desktop\\AUTOMATION\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
		//create a new instance of the ChromeDriver.
		WebDriver driver = new ChromeDriver();
		//navigate to the automation demo site page using GET method.
		driver.get("https://webdriveruniversity.com/Autocomplete-TextField/autocomplete-textfield.html");
		
		driver.manage().window().maximize();
			try
			{
			//locate the autoComplete input field 
			WebElement autocompleteinput = driver.findElement(By.xpath("//*[@id=\"myInput\"]"));//adjust the locate
					//Enter partial text to trigger autoComplete suggestions 
			         autocompleteinput.sendKeys("D");
			  	
					// Wait for suggestions to appear

					WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

					List<WebElement> suggestions = wait.until(

					ExpectedConditions.visibilityOfAllElementsLocatedBy(By.xpath("//*[@id=\"myInputautocomplete-list\"]/div[4]")) // Adjust the locator

					);

					// Print the suggestions (for debugging)

					System.out.println("Suggestions available:");

					for (WebElement suggestion : suggestions)

					{

					System.out.println(suggestion.getText());

					}

					// Select a suggestion based on text or index

					String desiredSuggestion = ("Donuts"); // Replace with actual text

					for (WebElement suggestion : suggestions)

					{

					if (suggestion.getText().equals(desiredSuggestion))

					{

					suggestion.click();

					break;

					}

					}

					} 
			         catch (Exception P)

					{

					P.printStackTrace();

					} finally

					{

					//driver.quit(); // Close the browser after the test

					 }

					   }
		                  }
	
	
	


