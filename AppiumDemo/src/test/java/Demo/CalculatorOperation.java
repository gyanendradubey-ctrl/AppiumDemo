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

public class CalculatorOperation {

	public static void main(String[] args) throws MalformedURLException, URISyntaxException {
		// TODO Auto-generated method stub

		DesiredCapabilities capabilities=new DesiredCapabilities();
		
		//6799e33 u0 com.oneplus.calculator/com.android.calculator2.Calculator
		capabilities.setCapability("appPackage","com.oneplus.calculator");
		capabilities.setCapability("appActivity", "com.android.calculator2.Calculator");
		
		URL urll=new URI("http://127.0.0.1:4723/").toURL();
		
		UiAutomator2Options options=new UiAutomator2Options()
		  .setPlatformName("Andriod")
		  .setPlatformName("OnePlus CPH2467")
		  .setAutomationName("UiAutomator2");
		
		AndroidDriver driver = new AndroidDriver(new URL("http://127.0.0.1:4723"), options);
		
		//Click on first operation
		System.out.println("Apply first no");
		WebElement w=driver.findElement(By.xpath("//android.widget.Button[@resource-id=\"com.oneplus.calculator:id/digit_8\"]"));
		WebElement wk=driver.findElement(By.xpath("//android.widget.Button[@resource-id=\"com.oneplus.calculator:id/digit_8\"]"));
		w.click();
		wk.click();
		
		//Click on + option
		System.out.println("Apply + option");
		WebElement w1=driver.findElement(By.xpath("//android.widget.Button[@resource-id=\"com.oneplus.calculator:id/img_op_add\"]"));
		w1.click();
		
		//Click on second operation
		System.out.println("Apply 2nd no");
		WebElement w2=driver.findElement(By.xpath("//android.widget.Button[@resource-id=\"com.oneplus.calculator:id/digit_9\"]"));
		w2.click();
		
		//click on display result portion
		System.out.println("Press equal sign");
		WebElement w3=driver.findElement(By.xpath("//android.widget.Button[@resource-id=\"com.oneplus.calculator:id/img_eq\"]"));
		w3.click();
		
		System.out.println("Show result");
		WebElement w4=driver.findElement(By.xpath("//android.widget.TextView[@resource-id=\"com.oneplus.calculator:id/result\"]"));
		w4.click();
		
	}

}
