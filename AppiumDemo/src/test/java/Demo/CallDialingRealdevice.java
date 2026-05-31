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

public class CallDialingRealdevice {

	public static void main(String[] args) throws MalformedURLException, URISyntaxException, InterruptedException {
		// TODO Auto-generated method stub
		DesiredCapabilities capabilities=new DesiredCapabilities();
		
		//com.google.android.dialer/com.google.android.dialer.extensions.GoogleDialtactsActivity
		capabilities.setCapability("appPackage", "com.google.android.dialer");
		capabilities.setCapability("appActivity","com.google.android.dialer.extensions.GoogleDialtactsActivity");
		UiAutomator2Options options=new UiAutomator2Options()
			.setPlatformName("Android")
			.setPlatformName("OnePlus CPH2467")
			.setAutomationName("UiAutomator2");
		
	/*	UiAutomator2Options options = new UiAutomator2Options()
			    .setPlatformName("Android")
			    .setAutomationName("UiAutomator2")
			    .setDeviceName("OnePlus CPH2467")
			    .setApp("C:\\TestingAPKs\\ApiDemos-debug.apk");*/

			// Initialize the driver
			AndroidDriver driver = new AndroidDriver(new URL("http://127.0.0.1:4723/"), options);
			System.out.println("Hello");
		
		//Dialpad opertions
		System.out.println("click first no");
		WebElement w1=driver.findElement(By.xpath("//android.widget.TextView[@resource-id=\"com.google.android.dialer:id/dialpad_key_number\" and @text=\"9\"]"));
		w1.click();
		
		System.out.println("click 2nd no");
		WebElement w2=driver.findElement(By.xpath("//android.widget.TextView[@resource-id=\"com.google.android.dialer:id/dialpad_key_number\" and @text=\"9\"]"));
		w2.click();
		
		System.out.println("click 3rd no");
		WebElement w3=driver.findElement(By.xpath("//android.widget.FrameLayout[@content-desc=\"2,ABC\"]"));
		w3.click();
		
		System.out.println("click 4th no");
		WebElement w4=driver.findElement(By.xpath("//android.widget.FrameLayout[@content-desc=\"2,ABC\"]"));
		w4.click();
		
		System.out.println("click 5th no");
		WebElement w5=driver.findElement(By.xpath("//android.widget.FrameLayout[@content-desc=\"2,ABC\"]"));
		w5.click();
		
		System.out.println("click 6th no");
		WebElement w6=driver.findElement(By.xpath("//android.widget.FrameLayout[@content-desc=\"5,JKL\"]"));
		w6.click();
		
		System.out.println("click 7th no");
		WebElement w7=driver.findElement(By.xpath("//android.widget.FrameLayout[@content-desc=\"5,JKL\"]"));
		w7.click();
		
		System.out.println("click 8th no");
		WebElement w8=driver.findElement(By.xpath("//android.widget.FrameLayout[@content-desc=\"7,PQRS\"]"));
		w8.click();
		
		System.out.println("click 9th no");
		WebElement w9=driver.findElement(By.xpath("//android.widget.FrameLayout[@content-desc=\"7,PQRS\"]"));
		w9.click();
		
		System.out.println("click 10th no");
		WebElement w10=driver.findElement(By.xpath("//android.widget.FrameLayout[@content-desc=\"7,PQRS\"]"));
		w10.click();
		
		System.out.println("calling now");
		WebElement w11=driver.findElement(By.xpath("//android.widget.Button[@content-desc=\"dial\"]"));
		w11.click();
		
		System.out.println("Calling You ! Hi how r u"); 
		Thread.sleep(5000);
		
		driver.quit();

	}

}
