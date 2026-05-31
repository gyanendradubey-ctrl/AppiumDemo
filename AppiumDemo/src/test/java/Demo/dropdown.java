package Demo;

import java.net.MalformedURLException;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.DesiredCapabilities;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;

public class dropdown {

	public static void main(String[] args) throws MalformedURLException, URISyntaxException, InterruptedException {
		// TODO Auto-generated method stub
		
		DesiredCapabilities capabilities=new DesiredCapabilities();
		capabilities.setCapability("Package", "");
		capabilities.setCapability("appActivity","");
		
	    UiAutomator2Options options=new UiAutomator2Options()
	    		
	    		.setPlatformName("Android")
	    		.setPlatformName("OnePlus CPH2467")
	    		.setAutomationName("UiAutomator2")
	            .setApp("C:\\TestingAPKs\\ApiDemos-debug.apk");
	    
	   URL urll=new URI("http://127.0.0.1:4723").toURL();
			   
	   AndroidDriver driver=new AndroidDriver(new URL("http://127.0.0.1:4723"),options);
		
		System.out.println("Application started");
		
		//click on view button
		WebElement wb=driver.findElement(By.xpath("//android.widget.TextView[@content-desc=\"Views\"]"));
		wb.click();
		System.out.println("View button clicked successfully");
		
		//click on controls
		WebElement wb1=driver.findElement(By.xpath("//android.widget.TextView[@content-desc=\"Controls\"]"));
		wb1.click();
		
		System.out.println("Control button clicked successfully");
		
		//click on light theme
		WebElement wb2=driver.findElement(By.xpath("//android.widget.TextView[@content-desc=\"1. Light Theme\"]"));
		wb2.click();
		
		System.out.println("light theme clicked successfully");
	   
		//Click on dropdown 
		
		System.out.println("Dropdown clicked successfully");
		WebElement wb3=driver.findElement(By.xpath("//android.widget.TextView[@resource-id=\"android:id/text1\"]"));
		wb3.click();

		//click on first radio button in dropdown
		//System.out.println("radio button clicked successfully");
		//driver.findElement(By.xpath("//android.widget.CheckedTextView[@resource-id=\"android:id/text1\" and @text=\"Mercury\"]")).click();
		//wb3.click();
		
		//click on 2nd radio button in dropdown
				System.out.println("radio 2nd button clicked successfully");
				
				Thread.sleep(3000);
		driver.findElement(By.xpath("//android.widget.CheckedTextView[@resource-id=\"android:id/text1\" and @text=\"Venus\"]")).click();

		
		Thread.sleep(5000);
		driver.quit();
	}

}
