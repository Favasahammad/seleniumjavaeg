package AUTOMATIONDEMOSITE;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class demosite {

	public static <languages> void main(String[] args) {
		// TODO Auto-generated method stub
		
		//set the path to the ChromeDriver executable.
		System.setProperty("webdriver.chrome.driver","C:\\Users\\favas\\OneDrive\\Desktop\\AUTOMATION\\chromedriver-win64\\chromedriver-win64\\\\chromedriver.exe");
		//create a new instance of the ChromeDriver. 
		WebDriver driver = new ChromeDriver();
		//navigate to the automation demo site page using GET method.
    	driver.get("https://demo.automationtesting.in/Register.html");
    	//maximize the window
       driver.manage().window().maximize();
     //find the first name input field and enter your first name
       WebElement firstname = driver.findElement(By.xpath("//*[@id=\"basicBootstrapForm\"]/div[1]/div[1]/input"));
     firstname.sendKeys("favas");
   //find the last name input field and enter your last name
      WebElement  lastname = driver.findElement(By.xpath("//*[@id=\"basicBootstrapForm\"]/div[1]/div[2]/input"));
    lastname.sendKeys("ahammad");
  //find the address input field and enter your address
    WebElement address = driver.findElement(By.xpath("//*[@id=\"basicBootstrapForm\"]/div[2]/div/textarea"));
    address.sendKeys("ipcs");  
  //find the email address input field and enter your email address
    WebElement emailaddress = driver.findElement(By.xpath("//*[@id=\"eid\"]/input"));
    emailaddress.sendKeys("favasahammad2244@gmail.com");
  //find phone number input field and enter your phone number
    WebElement phonenumber = driver.findElement(By.xpath("//*[@id=\"basicBootstrapForm\"]/div[4]/div/input"));
    phonenumber.sendKeys("1234567891");
  //option button
    WebElement gender = driver.findElement(By.xpath("//*[@id=\"basicBootstrapForm\"]/div[5]/div/label[1]"));
    gender .click();
  //check box
    WebElement hobbies = driver.findElement(By.xpath("//*[@id=\"checkbox1\"]"));
    hobbies.click();
  //Languages
  //Select Languages = new Select(driver.findElement(By.id("msdd")));
  // Languages.selectByIndex(3);
  //select skills
    Select dropskills = new Select(driver.findElement(By.id("Skills")));
     dropskills.selectByIndex(64); 
   //select value from visible text)
   //dropskills.selectByVisibleText("C++");
   //select value using index
   //dropskills.selectByIndex(3);
   //select value using by value
   //dropskills.selectByValue("C++");
   //select country
    // Select dropcountry = new Select(driver.findElement(By.id("countries")));
        //dropcountry.selectByVisibleText("India");
   //select select country
   //Select selectcountry = new Select(driver.findElement(By.id("select2-country-container")));
   //selectcountry.selectByValue("Hong Kong");
   //date of birth
        Select dropdate = new Select(driver.findElement(By.id("daybox")));

        dropdate.selectByIndex(10);

        Select dropmonth = new Select(driver.findElement(By.xpath("//*[@id=\"basicBootstrapForm\"]/div[11]/div[2]/select")));
        dropmonth.selectByIndex(4);

        Select dropyear = new Select(driver.findElement(By.xpath("//*[@id=\"yearbox\"]")));

        dropyear.selectByIndex(29);
      //find the password input field and enter your password.
          WebElement password = driver.findElement(By.xpath("//*[@id=\"firstpassword\"]"));
         password.sendKeys("abcdefgh@12345");
       //find the confirm password input field and enter your confirm password.
    WebElement cnfrmpassword = driver.findElement(By.xpath("//*[@id=\"secondpassword\"]"));
      cnfrmpassword.sendKeys("abcdefgh@12345");
    //find the submit button and click it    
    WebElement submit = driver.findElement(By.xpath("//*[@id=\"submitbtn\"]"));
      submit.click();
    //find the refresh button and click it
    //WebElement Refresh = driver.findElement(By.id("Button1"));
    //Refresh.click();
    //driver.close();
}
}