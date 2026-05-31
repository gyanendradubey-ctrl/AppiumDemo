
//Assignment 3

package Demo;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class CssExample {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		

		WebDriver driver=new ChromeDriver();
		
		driver.get("https://www.demo.guru99.com/test/facebook.html");
		driver.getTitle();
		
		System.out.println("title is:"+driver.getTitle() );
		
		WebElement wb2=driver.findElement(By.cssSelector("input[name='email']"));
		
		wb2.sendKeys(("ABC@gmail.com"));
		
       WebElement wb3=driver.findElement(By.cssSelector("input[name='email']"));
		
		wb3.sendKeys(("xyzpqr"));
		
		Thread.sleep(5000);
		
		driver.findElement(By.cssSelector("input[value='Log In']")).click();
		
		  Thread.sleep(5000);
		  System.out.println("Click successfully" );
	}

}
