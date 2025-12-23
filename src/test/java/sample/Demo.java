package sample;

import java.io.File;
import java.net.MalformedURLException;
import java.net.URL;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import io.appium.java_client.service.local.AppiumDriverLocalService;
import io.appium.java_client.service.local.AppiumServiceBuilder;

public class Demo {

	public static void main(String[] args) throws MalformedURLException {

		// To start the server
//		AppiumDriverLocalService build = new AppiumServiceBuilder()
//				.withAppiumJS(new File(
//						"C:\\Users\\welcome\\AppData\\Roaming\\npm\\node_modules\\appium\\build\\lib\\main.js"))
//				.withIPAddress("127.0.0.1").usingPort(4723).build();
//		build.start();

		// Android-Windows
		// Appium-Android-UiAutomator2-UiAutomator2options-Pre defined class-object

		UiAutomator2Options uiautomator2options = new UiAutomator2Options();
		uiautomator2options.setCapability("deviceName", "sel");
		uiautomator2options.setCapability("app",
				"C:\\Users\\welcome\\eclipse-workspace\\Appium\\src\\test\\resources\\ApiDemos-debug.apk");

		URL url = new URL("http://127.0.0.1:4723/");
		AndroidDriver driver = new AndroidDriver(url, uiautomator2options);
		
		//driver.findElement(AppiumBy.accessibilityId(""))

	}
}
