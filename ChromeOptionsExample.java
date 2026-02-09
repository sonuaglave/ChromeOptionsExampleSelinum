package SauceDemo;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.JavascriptExecutor;

public class ChromeOptionsExample {

    public static void main(String[] args) throws InterruptedException {

        ChromeOptions options = new ChromeOptions();

        options.addArguments(
                "--disable-gpu",
                "--disable-extensions",
                "--disable-notifications",
                "--incognito",
                "--remote-allow-origins=*",
                "--window-size=1920,1080"
        );

        WebDriver driver = new ChromeDriver(options);

        // First tab
        driver.get("https://www.google.com");
        Thread.sleep(2000);

        JavascriptExecutor js = (JavascriptExecutor) driver;

        // Second tab
        js.executeScript("window.open('https://www.youtube.com','_blank');");
        Thread.sleep(2000);

        // Third tab
        js.executeScript("window.open('https://www.github.com','_blank');");
        Thread.sleep(2000);

        // Switch between tabs and print titles
        for (String handle : driver.getWindowHandles()) {
            driver.switchTo().window(handle);
            System.out.println(driver.getTitle());
        }

        Thread.sleep(3000);
        // Close browser
         driver.quit();
    }
}
