package finaldemoqa;

import java.time.Duration;
import org.openqa.selenium.*;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;
import finaldemoqa.BaseTest;
import org.testng.annotations.Test;
import org.testng.Assert;

public class elements extends BaseTest  {
	
	 //ChromeDriver driver = new ChromeDriver();

     //driver.manage().window().maximize();
     //driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

     @Test(priority = 1)
     public void textbox() throws InterruptedException{
		
		driver.get("https://demoqa.com/text-box");

        driver.findElement(By.id("userName")).sendKeys("Niveditha");
        driver.findElement(By.id("userEmail")).sendKeys("test@gmail.com");
        driver.findElement(By.id("currentAddress")).sendKeys("Bangalore");
        driver.findElement(By.id("permanentAddress")).sendKeys("India");
        
        WebElement submit = driver.findElement(By.id("submit"));

        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].scrollIntoView(true);", submit);

        submit.click();

        //driver.findElement(By.id("submit")).click();
        Thread.sleep(2000);
        System.out.println("Textbox testcase passed");

	}
     @Test(priority = 2)
	public void checkbox() throws InterruptedException{
    	 
    	 JavascriptExecutor js = (JavascriptExecutor) driver;
    	 js.executeScript("window.scrollTo(0, 0);");
         
         driver.findElement(By.xpath("//span[text()='Check Box']")).click();
         WebElement parentcheckbox= driver.findElement(By.cssSelector(".rct-checkbox"));
         js.executeScript("arguments[0].scrollIntoView(true);", parentcheckbox);
         parentcheckbox.click();
         
            Thread.sleep(2000);
            System.out.println("checkbox testcase passed");

	}
     @Test(priority = 3)
	public void radiobutton() throws InterruptedException{
		
		JavascriptExecutor js = (JavascriptExecutor) driver;
		 js.executeScript("window.scrollTo(0, 0);");
	        
	        driver.findElement(By.xpath("//span[text()='Radio Button']")).click();
	        //By yesRadio = By.xpath("//label[text()='Yes']");

	        WebElement yes= driver.findElement(By.xpath("//label[@for='yesRadio']"));
	        js.executeScript("arguments[0].scrollIntoView(true);", yes);
	        yes.click();
	        Thread.sleep(2000);
	        System.out.println("radio button testcase passed");

	}
     @Test(priority = 4)
	public void webtables()throws InterruptedException {
		JavascriptExecutor js = (JavascriptExecutor) driver;
		 driver.get("https://demoqa.com/webtables");

	        WebElement  addNewRecordButton=  driver.findElement(By.id("addNewRecordButton"));
	        js.executeScript("arguments[0].scrollIntoView(true);", addNewRecordButton);
	        addNewRecordButton.click();
	        
	        driver.findElement(By.id("firstName")).sendKeys("John");
	        driver.findElement(By.id("lastName")).sendKeys("David");
	        driver.findElement(By.id("userEmail")).sendKeys("john@gmail.com");
	        driver.findElement(By.id("age")).sendKeys("25");
	        driver.findElement(By.id("salary")).sendKeys("50000");
	        driver.findElement(By.id("department")).sendKeys("QA");

	        driver.findElement(By.id("submit")).click();
	        Thread.sleep(2000);
	        
	        System.out.println("webtables testcase passed");

	}
     @Test(priority = 5)
	public void links() throws InterruptedException{
		JavascriptExecutor js = (JavascriptExecutor) driver;
		 driver.get("https://demoqa.com/links");

	        WebElement  Home=driver.findElement(By.linkText("Home"));
	        js.executeScript("arguments[0].scrollIntoView(true);", Home);
	        Home.click();
	        Thread.sleep(2000);

	        // Switch back to main tab
	        driver.switchTo().window(driver.getWindowHandles().iterator().next());
	        System.out.println("lINKS testcase passed");

	}


}
