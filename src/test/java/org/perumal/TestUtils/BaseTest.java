package org.perumal.TestUtils;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import io.appium.java_client.service.local.AppiumDriverLocalService;
import org.perumal.framework.utils.AppiumUtils;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

public class BaseTest extends AppiumUtils {

    public AppiumDriverLocalService service;
    public AndroidDriver driver;

    @BeforeClass(alwaysRun = true)
    public void ConfigureAppium() throws IOException {
        //without appium in terminal
//        service = new AppiumServiceBuilder().withAppiumJS(new File("C:\\Users\\ICANIO-10109\\AppData\\Roaming\\npm\\node_modules\\appium\\build\\lib\\main.js")).withIPAddress("127.0.0.1").usingPort(4723).build();
//        service.start();

        Properties prop = new Properties();
        FileInputStream fis = new FileInputStream(System.getProperty("user.dir")+"//src/main/java/org/perumal/framework/config/properties/data.properties");

        // Load properties first, then read values from them (fixes using prop.getProperty before prop.load)
        prop.load(fis);

        String ipAddress = System.getProperty("ipAddress") != null ? System.getProperty("ipAddress") : prop.getProperty("ipAddress");
        if (ipAddress == null || ipAddress.isEmpty()) {
            ipAddress = "127.0.0.1"; // safe default
        }
        String port = System.getProperty("port") != null ? System.getProperty("port") : prop.getProperty("port");
        if (port == null || port.isEmpty()) {
            port = "4723"; // safe default
        }

        service = startAppiumServer(ipAddress, Integer.parseInt(port));
        UiAutomator2Options options = new UiAutomator2Options();
        //Mobile name
        options.setDeviceName(prop.getProperty("AndroidDeviceName"));
        //App path in window
        options.setApp(System.getProperty("user.dir")+"//src//test//java//resources//PyOlliv.apk");

        driver = new AndroidDriver(service.getUrl(),options);
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
    }


    @AfterClass(alwaysRun = true)
    public void tearDown(){
        if (driver != null) {
            try {
                driver.quit();
            } catch (Exception ignored) {
                // ignore errors on quit
            }
            driver = null;
        }
        if (service != null) {
            try {
                service.stop();
                // give the OS a moment to release the port/process
                Thread.sleep(800);
            } catch (Exception ignored) {
                // ignore stop errors
            } finally {
                service = null;
            }
        }
    }
}