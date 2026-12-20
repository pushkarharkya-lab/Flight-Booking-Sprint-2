
package com.flight.tests;

import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;
import org.testng.annotations.Test;

public class PassengerDetailsTest extends BaseTest {

    @Test
    public void checkPassengerDetails() {

        // Select departure city
        Select from = new Select(driver.findElement(By.name("fromPort")));
        from.selectByVisibleText("Boston");

        // Select destination city
        Select to = new Select(driver.findElement(By.name("toPort")));
        to.selectByVisibleText("London");

        // Search for flights
        driver.findElement(By.cssSelector("input[type='submit']")).click();

        // Select the first available flight
        driver.findElement(
            By.cssSelector("table tbody tr:first-child input[type='submit']")
        ).click();

        // Verify passenger details form
        Assert.assertTrue(driver.findElement(By.id("inputName")).isDisplayed(),
                "Passenger name field is not displayed!");

        Assert.assertTrue(driver.findElement(By.id("address")).isDisplayed(),
                "Address field is not displayed!");

        Assert.assertTrue(driver.findElement(By.id("city")).isDisplayed(),
                "City field is not displayed!");

        Assert.assertTrue(driver.findElement(By.id("creditCardNumber")).isDisplayed(),
                "Credit card field is not displayed!");

        System.out.println("Passenger details form is displayed successfully!");
    }
}
