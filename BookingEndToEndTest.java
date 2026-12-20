
package com.flight.tests;

import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;
import org.testng.annotations.Test;

public class BookingEndToEndTest extends BaseTest {

    @Test
    public void bookFlight() {

        // Select departure city
        Select from = new Select(driver.findElement(By.name("fromPort")));
        from.selectByVisibleText("Boston");

        // Select destination city
        Select to = new Select(driver.findElement(By.name("toPort")));
        to.selectByVisibleText("London");

        // Search flights
        driver.findElement(By.cssSelector("input[type='submit']")).click();

        // Choose first flight
        driver.findElement(
            By.cssSelector("table tbody tr:first-child input[type='submit']")
        ).click();

        // Enter passenger details
        driver.findElement(By.id("inputName")).sendKeys("Rahul Sharma");
        driver.findElement(By.id("address")).sendKeys("Mumbai");
        driver.findElement(By.id("city")).sendKeys("Mumbai");
        driver.findElement(By.id("state")).sendKeys("Maharashtra");
        driver.findElement(By.id("zipCode")).sendKeys("401303");

        // Enter demo card details
        driver.findElement(By.id("creditCardNumber"))
                .sendKeys("1234567890123456");

        driver.findElement(By.id("nameOnCard"))
                .sendKeys("Rahul Sharma");

        // Select card type
        Select card = new Select(driver.findElement(By.id("cardType")));
        card.selectByVisibleText("Visa");

        // Purchase flight
        driver.findElement(By.cssSelector("input[type='submit']")).click();

        // Verify booking confirmation
        String message = driver.findElement(By.tagName("h1")).getText();

        Assert.assertTrue(
            message.contains("Thank you for your purchase"),
            "Booking confirmation message was not displayed!"
        );

        System.out.println("Flight booking completed successfully!");
    }
}
