package Selinium_Topics;

import java.io.File;
import java.io.IOException;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Screenshot {

    public static void main(String[] args) throws IOException {

        // Launch browser
        WebDriver driver = new ChromeDriver();

        // Open website
        driver.get("https://www.google.com");

        // Take screenshot
        File screenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);

        // Destination path
        File destination = new File("C:\\SELENIUM\\homePageScreenshot.png");

        // Copy screenshot to folder
        FileUtils.copyFile(screenshot, destination);

        System.out.println("Screenshot saved successfully");

        // Close browser
        driver.quit();
    }
}