package Demo;

import java.awt.Dimension;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.time.Duration;
import java.util.Collections;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Pause;
import org.openqa.selenium.interactions.PointerInput;
import org.openqa.selenium.interactions.Sequence;
import org.openqa.selenium.remote.DesiredCapabilities;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;

public class ScrollTest {

	public static void main(String[] args) throws MalformedURLException, URISyntaxException, InterruptedException {
		// TODO Auto-generated method stub
     DesiredCapabilities capabilities=new DesiredCapabilities();
     
     //io.appium.android.apis/io.appium.android.apis.ApiDemos
     capabilities.setCapability("Package", "io.appium.android.apis");
		capabilities.setCapability("appActivity","io.appium.android.apis.ApiDemos");
     
     URL urll=new URI("http://127.0.0.1:4723").toURL();
     
     UiAutomator2Options options=new UiAutomator2Options()
     
              .setPlatformName("Android")
              .setDeviceName("OnePlus CPH2467")
              .setAutomationName("UiAutomator2")
              .setApp("C:\\TestingAPKs\\ApiDemos-debug.apk");
     AndroidDriver driver=new AndroidDriver(new URL("http://127.0.0.1:4723"),options);
    // AndroidDriver driver=new AndroidDriver(new URI("http://127.0.0.1:4723"),options);
     
     //click on view button
     WebElement wb=driver.findElement(By.xpath("//android.widget.TextView[@content-desc=\"Views\"]"));
		wb.click();
		System.out.println("View button clicked successfully");
     
     //Get screen size
     
     System.out.println("get window size");
     org.openqa.selenium.Dimension size= driver.manage().window().getSize();
      
     //find the the center position where we startscrolling
     System.out.println("Get the center point to scrolling");
     
     int startx=size.getWidth()/2;
     int starty=size.height/2;
      
      int endx=startx;
      //int endy=starty/2;
      int endy=(int)(size.getHeight()*.25);
     
      PointerInput finger1=new PointerInput(PointerInput.Kind.TOUCH, "finger1");
     
      Sequence sequence=new Sequence(finger1, 1)
       .addAction(finger1.createPointerMove(Duration.ZERO,PointerInput.Origin.viewport(), startx,starty))
       .addAction(finger1.createPointerDown(PointerInput.MouseButton.LEFT.asArg()))
       .addAction(new Pause(finger1,Duration.ofMillis(2000)))
       .addAction(finger1.createPointerMove(Duration.ofMillis(100),PointerInput.Origin.viewport(),endx,endy))
       .addAction(finger1.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));
      
      //perform sequence of actions
      driver.perform(Collections.singletonList(sequence));
      
      System.out.println("Work DONE");
     Thread.sleep(5000);
      
      driver.quit();
	}

}


