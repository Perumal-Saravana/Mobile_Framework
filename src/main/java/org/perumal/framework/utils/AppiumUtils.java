package org.perumal.framework.utils;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.service.local.AppiumDriverLocalService;
import io.appium.java_client.service.local.AppiumServiceBuilder;
import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.List;

public class AppiumUtils {

    public AppiumDriverLocalService service;

    public List<HashMap<String, String>> getJsonData(String jsonFilePath) throws IOException {

        // conver json file content to json string
        String jsonContent = FileUtils.readFileToString(new File(jsonFilePath), StandardCharsets.UTF_8);

        ObjectMapper mapper = new ObjectMapper();
        List<HashMap<String, String>> data = mapper.readValue(jsonContent,
                new TypeReference<List<HashMap<String, String>>>() {});
        return data;
    }

    public AppiumDriverLocalService startAppiumServer(String IpAddress, int port){
        // if a service was previously started and not stopped, try to stop it first to avoid port binding issues
        try {
            if (service != null && service.isRunning()) {
                try { service.stop(); } catch (Exception ignored) {}
                service = null;
                // small pause to allow OS to release resources
                Thread.sleep(500);
            }
        } catch (Exception ignored) {
            // ignore any errors while stopping previous service
        }

        service = new AppiumServiceBuilder().withAppiumJS(new File("C:\\Users\\Perum\\AppData\\Roaming\\npm\\node_modules\\appium\\build\\lib\\main.js")).withIPAddress(IpAddress).usingPort(port).build();
        service.start();
        return service;
    }

    public String getScreenshotpath(String testcaseName, AppiumDriver driver) throws IOException {
        File source = driver.getScreenshotAs(OutputType.FILE);
        String destinationFile =System.getProperty("user.dir")+"//reports"+testcaseName+".png";
        FileUtils.copyFile(source, new File(destinationFile));
        return destinationFile;
    }
}