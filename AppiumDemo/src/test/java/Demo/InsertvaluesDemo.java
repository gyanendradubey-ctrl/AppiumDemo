package Demo;

import java.net.MalformedURLException;
import java.net.URI;
import java.net.URL;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.DesiredCapabilities;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;

public class InsertvaluesDemo {

	public static void main(String[] args) throws MalformedURLException, InterruptedException {
		// TODO Auto-generated method stub

		
		DesiredCapabilities capabilities=new DesiredCapabilities();
		System.out.println("platformName--Android");
		//capabilities.setCapability("platformName", "Android");
		System.out.println("deviceName--OnePlus CPH2467");
		//capabilities.setCapability("deviceName", "OnePlus CPH2467");
		System.out.println("automationName-uiAutomator2");
		//capabilities.setCapability("automationName", "uiAutomator2");
		System.out.println("ApiDemoapp-Installed");
		//capabilities.setCapability("app", "C:\\TestingAPKs\\ApiDemos-debug.apk");
		System.out.println("paltform version is 15");
		//capabilities.setCapability("platformversion", "15");
		System.out.println("App package is included");
		//capabilities.setCapability("appPacakge", "993e2a9 u0 io.appium.android.apis");
		System.out.println("App activity is included");
		//capabilities.setCapability("appActivity", "io.appium.android.apis.ApiDemos");
		
		System.out.println("URL and adroid Driver is specified");
		
		URL urll=URI.create("http://127.0.0.1:4723/").toURL();
		
		UiAutomator2Options options = new UiAutomator2Options()
				.setPlatformName("Android")
				.setDeviceName("Android Emulator") // or your specific device ID
				.setAutomationName("UiAutomator2")
				.setApp("C:\\\\TestingAPKs\\\\ApiDemos-debug.apk");
		        //@setplatformversion("15")
		        //.setappPackage("993e2a9 u0 io.appium.android.apis");
		        //.setappActivity("io.appium.android.apis.ApiDemos");

		AndroidDriver driver = new AndroidDriver(new URL("http://127.0.0.1:4723"), options);
		
			//AndroidDriver driver=new AndroidDriver(urll,capabilities);

				
				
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
				
				//Insert values in text box
				driver.findElement(By.xpath("//android.widget.EditText[@resource-id=\"io.appium.android.apis:id/edit\"]")).sendKeys("DEAR JIYA");
				
				System.out.println("Value Inserted successfully");
				
				//click on check box
				WebElement wb4=driver.findElement(By.xpath("//android.widget.CheckBox[@content-desc=\"Checkbox 1\"]"));
				wb4.click();
				System.out.println("check box selected successfully");
				
				//click on radio button
				
				WebElement wb5=driver.findElement(By.xpath("//android.widget.RadioButton[@content-desc=\"RadioButton 2\"]"));
				wb5.click();
				
				System.out.println("Radio button selected successfully");
				
				//android:id/text1
				Thread.sleep(5000);
				
				driver.quit();
		
		
		
		
		
		
		
	}

}
