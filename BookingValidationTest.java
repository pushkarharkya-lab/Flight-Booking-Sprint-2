
package com.flight.tests;

import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class BookingValidationTest extends BaseTest {

    @DataProvider(name = "passengerNames")
    public Object[][] getNames() {
        return new Object[][] {
            {"Rahul"},
            {"Amit"},
            {"Priya"}
        };
    }

    @Test(dataProvider = "passengerNames")
    public void checkPassengerName(String name) {

        Select from = new Select(
            driver.findElement(By.name("fromPort"))
        );
        from.selectByVisibleText("Boston");

        Select to = new Select(
            driver.findElement(By.name("toPort"))
        );
        to.selectByVisibleText("London");

        driver.findElement(
            By.cssSelector("input[type='submit']")
        ).click();

        driver.findElement(
            By.cssSelector("table tbody tr:first-child input[type='submit']")
        ).click();

        driver.findElement(By.id("inputName")).sendKeys(name);

        String enteredName = driver.findElement(By.id("inputName"))
                .getAttribute("value");

        Assert.assertEquals(enteredName, name);

        System.out.println("Passenger name tested: " + name);
    }
}
