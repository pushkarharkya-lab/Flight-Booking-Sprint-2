
package com.flight.tests;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;

public class HomePageTest extends BaseTest {

    @Test
    public void checkHomePage() {

        // Check website title
        String title = driver.getTitle();

        Assert.assertTrue(title.length() > 0);

        // Check website URL
        String url = driver.getCurrentUrl();

        Assert.assertTrue(url.contains("blazedemo.com"));

        // Check departure city dropdown
        Assert.assertTrue(driver.findElement(By.name("fromPort")).isDisplayed());

        // Check destination city dropdown
        Assert.assertTrue(driver.findElement(By.name("toPort")).isDisplayed());

        System.out.println("Home page is working properly");
    }
}