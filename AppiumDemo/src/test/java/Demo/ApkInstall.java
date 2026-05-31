package Demo;

import java.net.MalformedURLException;
import java.net.URI;
//import java.net.URL;
import java.net.URL;

//import javax.print.DocFlavor.URL;

import org.openqa.selenium.remote.DesiredCapabilities;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;

public class ApkInstall {

	public static void main(String[] args) throws MalformedURLException, InterruptedException {
		// TODO Auto-generated method stub

		DesiredCapabilities capabilities=new DesiredCapabilities();
		System.out.println("Application 1");
		//capabilities.setCapability("platformName", "Android");
		System.out.println("Application 2");
		//capabilities.setCapability("deviceName", "Android Emulator");
		System.out.println("Application 3");
		//capabilities.setCapability("automationName", "uiAutomator2");
		System.out.println("Application 4");
		//capabilities.setCapability("app", "C:\\TestingAPKs\\com.androidapks.tekken3_v1.3-6_Android-4.4.apk");
		System.out.println("Application 5");
		//capabilities.setCapability("platformversion", "14");
		System.out.println("Application 6");

		UiAutomator2Options options = new UiAutomator2Options()
				.setPlatformName("Android")
				.setDeviceName("Android Emulator") // or your specific device ID
				.setAutomationName("UiAutomator2")
				.setApp("C:\\TestingAPKs\\com.androidapks.tekken3_v1.3-6_Android-4.4.apk");

		AndroidDriver driver = new AndroidDriver(new URL("http://127.0.0.1:4723"), options);
		//URL url=URI.create("http://127.0.0.1:4723/").toURL();

		//AndroidDriver driver=new AndroidDriver(url,capabilities);

		//URL url=URI.create("http://127.0.0.1:4723/").toURL();
		//AndroidDriver driver=new AndroidDriver(url,capabilities);
		System.out.println("Application started");
		
		Thread.sleep(5000);
		driver.quit();
	}

}
