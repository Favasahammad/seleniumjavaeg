package webtablesEG;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class tablescontentDEMO {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//set the path to the ChromeDriver executable.
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\favas\\OneDrive\\Desktop\\AUTOMATION\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
		//create a new instance of the ChromeDriver. 

		WebDriver driver = new ChromeDriver();
		//navigate to the automation demo site page using GET method.

  	driver.get("https://www.tutorialspoint.com/selenium/practice/webtables.php");
	//maximize the window

     driver.manage().window().maximize();
     WebElement table = driver.findElement(By.xpath("/html/body/main/div/div/div[2]/form/div[2]"));
     //Get all rows of the table

     java.util.List<WebElement>rows =table.findElements(By.tagName("tr"));
     //Iterate through each row

     for(int i=1;i<rows.size();i++)
    	 //get all columns of the current row

     {
    	 java.util.List<WebElement>columns=rows.get(i).findElements(By.tagName("td"));
         //extract and print values from each column

    	 for(WebElement column:columns)
    		 
         {

         System.out.print(column.getText()+ "\t");
         }      
         //Move to the next line after printing values of a raw

        System.out.println();
     }
	}
}  

