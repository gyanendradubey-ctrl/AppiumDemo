package Demo;

import org.openqa.selenium.Point;
//import java.awt.Point;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.time.Duration;
import java.util.Arrays;
import java.util.Collections;

import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Pause;
import org.openqa.selenium.interactions.PointerInput;
import org.openqa.selenium.interactions.Sequence;
import org.openqa.selenium.remote.DesiredCapabilities;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;

public class W3CprocessforDragDrop {

	public static void main(String[] args) throws MalformedURLException, URISyntaxException, InterruptedException {
		// TODO Auto-generated method stub

		DesiredCapabilities capabilities=new DesiredCapabilities();
		
		//io.appium.android.apis/io.appium.android.apis.ApiDemos}
		capabilities.setCapability("appPackage", "io.appium.android.apis");
		capabilities.setCapability("appActivity", "io.appium.android.apis.ApiDemos");
		
		UiAutomator2Options options = new UiAutomator2Options()
			    .setPlatformName("Android")
			    .setAutomationName("UiAutomator2")
			    .setDeviceName("OnePlus CPH2467")
			    .setApp("C:\\TestingAPKs\\ApiDemos-debug.apk");

			// Initialize the driver
			AndroidDriver driver = new AndroidDriver(new URL("http://127.0.0.1:4723/"), options);
			System.out.println("Hello");
		
		//click on view button
		
		  WebElement wb=driver.findElement(By.xpath("//android.widget.TextView[@content-desc=\"Views\"]"));
			wb.click();
			System.out.println("View button clicked successfully");
	    
			//click on drag and drop option
		WebElement w2=driver.findElement(By.xpath("//android.widget.TextView[@content-desc=\"Drag and Drop\"]"));
		w2.click();
		
		//Source 
		WebElement source=driver.findElement(By.xpath("//android.view.View[@resource-id=\"io.appium.android.apis:id/drag_dot_1\"]"));
		//w2.click();
		System.out.println("Source picked successfully");
		
		//Destination
		WebElement destination=driver.findElement(By.xpath("//android.view.View[@resource-id=\"io.appium.android.apis:id/drag_dot_2\"]"));
		//w2.click();
			
		Point sourceElementCenter=getCenter(source);
		
		Point targetElementCenter=getCenter(destination);
		
		PointerInput finger1=new PointerInput(PointerInput.Kind.TOUCH, "finger1");
		
		Sequence sequence=new Sequence(finger1, 1)
		
		  //move finger to the starting position
		  .addAction(finger1.createPointerMove(Duration.ZERO, PointerInput.Origin.viewport(),sourceElementCenter))
		  //finger coming down to contact with screen
		  .addAction(finger1.createPointerDown(PointerInput.MouseButton.LEFT.asArg())) 
		  
		  //for pausing for few miliseconds
		  .addAction(new Pause(finger1,Duration.ofMillis(5000)))
		  
		  //move finger to end position
		  .addAction(finger1.createPointerMove(Duration.ZERO, PointerInput.Origin.viewport(),targetElementCenter))
		  
		  // move finger up
		  
		  .addAction(finger1.createPointerUp(PointerInput.MouseButton.LEFT.asArg()))  ;
		
		//perform sequence of actions using collection as list
		
		driver.perform(Collections.singletonList(sequence));
	    
		//perform sequence of actions using Array as list
		
		//driver.perform(Arrays.asList(Sequence));
		
		  System.out.println("Work DONE");
		  Thread.sleep(5000);
		   driver.quit();
	}	
	
	//get center point 
	  private static Point getCenter(WebElement element)
		{
			
			Point location=element.getLocation();
			
			Dimension size=element.getSize();
			
			Point center=new Point(location.x+ size.width/2,location.y + size.height/2);
			
			return center;
			
		}

}
