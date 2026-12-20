
package com.flight.tests;

import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;
import org.testng.annotations.Test;

public class FlightSearchTest extends BaseTest {

    @Test
    public void searchFlight() {

        // Select departure city
        Select from = new Select(driver.findElement(By.name("fromPort")));
        from.selectByVisibleText("Boston");

        // Select destination city
        Select to = new Select(driver.findElement(By.name("toPort")));
        to.selectByVisibleText("London");

        // Click on Find Flights button
        driver.findElement(By.cssSelector("input[type='submit']")).click();

        // Check whether flight results are displayed
        String url = driver.getCurrentUrl();

        Assert.assertTrue(url.contains("reserve.php"));

        // Check flight table
        int rows = driver.findElements(By.cssSelector("table tbody tr")).size();

        Assert.assertTrue(rows > 0);

        System.out.println("Flight search is working properly");
    }
}
