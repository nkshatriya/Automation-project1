package practice;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class Ptest1 {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		System.setProperty("webdriver.chrome.driver", "C://eclipse/chromedriver.exe");
		WebDriver driver = new ChromeDriver(); //launch the Chrome Browse
		//ChromeDriver driver = new ChromeDriver();
		driver.get("http://demo.automationtesting.in/Register.html");

		driver.findElement(By.xpath("//input[@placeholder='First Name']")).sendKeys("John");
		driver.findElement(By.xpath("//input[@placeholder='Last Name']")).sendKeys("Smith");
		driver.findElement(By.xpath("//input[@type='email']")).sendKeys("Nkshatriya78@gmail.com");
	
		driver.findElement(By.xpath("//input[@type='tel']")).sendKeys("123456789");
		
		//if it's by name or Id
		//driver.findElement(By.name("userName")).sendKeys("tutorial");
		 //  driver.findElement(By.name("password")).sendKeys("tutorial");
		
		
		
		//Radio button
		WebElement ratiobtn = driver.findElement(By.xpath ("//input[@value='Male']"));
		ratiobtn.click();
		
		//(By.name("userName"))
		//input[@id='checkbox1']
		
		//CheckButton
		WebElement checkbtn = driver.findElement (By.id ("checkbox1"));
		checkbtn.click();
				
		//option[@value='Adobe Photoshop']
		///select[@id='Skills']
		//elect[@id='countries']
		//drop down 
		new Select(driver.findElement(By.id("Skills"))).selectByVisibleText("Adobe Photoshop");
		new Select(driver.findElement(By.id("countries"))).selectByVisibleText("Bangladesh");
		
		//select[@id='yearbox']
		new Select(driver.findElement(By.id("yearbox"))).selectByValue("1998");
		//select[@placeholder='Month']
		
		
		
		// if not by id, name, or class attributes	
	//	driver.findElement(By.cssSelector("font:contains("Password:")"));
		
		//Wait commands
		//WebDriverWait wait = new WebDriverWait(driver, 10);
		 
		// WebElement element = wait.until(ExpectedConditions.elementToBeClickable(By.id(>someid>)));

		
		//new Select(driver.findElement(By.xpath("//input[@placeholder='Month']"))).selectByVisibleText("March");
		
		//select[@id='daybox']
		new Select(driver.findElement(By.id("daybox"))).selectByValue("18");
		
		//button[@id='submitbtn']
		
		 driver.findElement(By.id("submitbtn")).submit();
		
		Thread.sleep(30000); // wait command
		
		// Assertion
	    String exptitle = "//title page of the website";
	    String acttitle = driver.getTitle();
	    if (acttitle.equals(exptitle)) 
	    	System.out.println ("Test for Verify flight is Passed");
	    	 
	    else 
	    	System.out.println ("Test for Verify flight is Failed");
		
		
		
		driver.close();
	}

}
//div[contains(text(),'Service has been deleted')]