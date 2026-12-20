
package com.flight.tests;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.AfterClass;

import java.time.Duration;

public class BaseTest {

    protected WebDriver driver;

    // Open browser once before each test class
    @BeforeClass
    public void openBrowser() {

        driver = new ChromeDriver();

        driver.manage().window().maximize();

        driver.manage().timeouts()
               .implicitlyWait(Duration.ofSeconds(10));

        driver.get("https://blazedemo.com/");
    }

    // Close browser once after each test class
    @AfterClass
    public void closeBrowser() {

        if (driver != null) {
            driver.quit();
        }
    }
}
