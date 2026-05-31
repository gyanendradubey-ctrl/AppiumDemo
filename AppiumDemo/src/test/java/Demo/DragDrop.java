package Demo;

import java.net.MalformedURLException;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.DesiredCapabilities;

import io.appium.java_client.TouchAction;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import io.appium.java_client.touch.LongPressOptions;
import io.appium.java_client.touch.offset.ElementOption;

public class DragDrop {

	public static void main(String[] args) throws MalformedURLException, URISyntaxException, InterruptedException {
		// TODO Auto-generated method stub
		
		
	DesiredCapabilities capabilities=new DesiredCapabilities();
	
	capabilities.setCapability("appPackage", "");
	capabilities.setCapability("appActivity","");
	
	UiAutomator2Options options=new UiAutomator2Options()
			
			.setPlatformName("Andriod")
			.setDeviceName("OnePlus CPH2467")
			.setAutomationName("UIAutomator2")
			.setApp("C:\\TestingAPKs\\ApiDemos-debug.apk");
	
	URL urll=new URI("http://127.0.0.1:4723").toURL();
	
	AndroidDriver driver=new AndroidDriver(new URL("http://127.0.0.1:4723"),options);
	
	  //click on view button
    WebElement wb=driver.findElement(By.xpath("//android.widget.TextView[@content-desc=\"Views\"]"));
		wb.click();
		System.out.println("View button clicked successfully");
    
		//click on drag and drop option
	WebElement w2=driver.findElement(By.xpath("//android.widget.TextView[@content-desc=\"Drag and Drop\"]"));
	w2.click();
	
	//System.out.println("Drag&Drop clicked successfully");
	
	//Source 
	WebElement source=driver.findElement(By.xpath("//android.view.View[@resource-id=\"io.appium.android.apis:id/drag_dot_1\"]"));
	//w2.click();
	System.out.println("Source picked successfully");
	
	//Destination
	WebElement destination=driver.findElement(By.xpath("//android.view.View[@resource-id=\"io.appium.android.apis:id/drag_dot_2\"]"));
	//w2.click();
	
	System.out.println("Destination picked successfully");
	
	//By using touch action class(for drag and drop we use touch action class but it is deprecated now but support is still in operation
	
	TouchAction action=new TouchAction(driver);
	
	action.longPress(LongPressOptions.longPressOptions().withElement(ElementOption.element(source))).moveTo(ElementOption.element(destination)).release().perform();
	
	System.out.println("Drag and dropped operation performed successfully");
	
	Thread.sleep(5000);
	
	driver.quit();
	 
	 
	
	
	
	
	
	
	
	}

	

}
