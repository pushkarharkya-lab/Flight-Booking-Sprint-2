# Flight Ticket Booking Automation

## Project Overview

This project is developed to automate the flight booking process on the BlazeDemo website using Java, Selenium WebDriver, TestNG and Apache Maven.

The project focuses on testing the main steps of a flight booking workflow, starting from opening the website and selecting cities to searching for flights, entering passenger details and verifying the booking confirmation.

It also includes validation scenarios to check how the website behaves when required information is missing or incorrect.

## Student Details

- **Name:** [Pushkar Harkya]
- **AF Code:** AF05376591
- **Project:** Flight Ticket Booking Automation
- **Project Type:** Selenium Automation Testing

## Website Under Test

[BlazeDemo](https://blazedemo.com/)

## Project Objectives

- Verify that the BlazeDemo home page opens correctly.
- Select departure and destination cities.
- Search for available flights.
- Verify the flight search results and displayed prices.
- Select a flight for booking.
- Enter passenger and payment details.
- Submit the booking form.
- Verify the booking confirmation message.
- Test form validation and other negative scenarios.
- Use Java, Selenium WebDriver and TestNG to automate test cases.

## Technologies and Tools Used

| Technology / Tool | Purpose |
|---|---|
| Java 17 or later | Programming language |
| Selenium WebDriver 4.39.0 | Browser automation |
| TestNG 7.11.0 | Testing framework |
| Apache Maven | Build and dependency management |
| Eclipse IDE | Development environment |
| Google Chrome | Browser used for testing |
| ChromeDriver / Selenium Manager | Chrome browser automation support |
| Git | Version control (if used) |
| GitHub | Repository hosting (if used) |

## Modules Covered

| Module | What is tested |
|---|---|
| Home Page | Website opening and home page elements |
| Flight Search | Departure city, destination city and search |
| Flight Selection | Flight results, prices and selecting a flight |
| Passenger Details | Passenger information form |
| Booking Validation | Required field and form validation |
| Booking Confirmation | Booking submission and confirmation |
| End-to-End Booking | Complete flight booking workflow |

### 1. Home Page Module

- Open the BlazeDemo website.
- Verify that the home page loads.
- Check that the departure and destination city options are available.

### 2. Flight Search Module

- Select a departure city.
- Select a destination city.
- Search for available flights.
- Verify that the flight results page is displayed.

### 3. Flight Selection Module

- Verify the available flight list.
- Check the displayed flight information and prices.
- Select a flight to continue with the booking.

### 4. Passenger Details Module

- Open the passenger details form.
- Enter passenger information.
- Enter the required payment details.
- Verify that the form accepts the entered information.

### 5. Booking Validation Module

- Check the behaviour when required details are missing.
- Verify form validation where applicable.
- Check that the booking flow responds as expected to invalid or incomplete input.

### 6. Booking Confirmation Module

- Submit the booking form.
- Verify that the confirmation page is displayed.
- Check for the expected confirmation message:

`Thank you for your purchase today!`

### 7. End-to-End Booking Module

- Open the website.
- Select Boston as the departure city.
- Select London as the destination city.
- Search for flights.
- Select a flight.
- Enter dummy passenger and payment information.
- Submit the booking.
- Verify the confirmation page.

Use only dummy information for testing. Do not enter real payment-card details.

## Project Structure

The following is the intended Maven test structure for this project. Adjust the tree if your Eclipse project contains different names or folders.

```text
FlightTicketBookingAutomation/
├── pom.xml
├── README.md
└── src/
    └── test/
        ├── java/
        │   └── com/
        │       └── flight/
        │           └── tests/
        │               ├── BaseTest.java
        │               ├── HomePageTest.java
        │               ├── FlightSearchTest.java
        │               ├── PassengerDetailsTest.java
        │               ├── BookingValidationTest.java
        │               └── BookingEndToEndTest.java
        └── resources/
            └── testng.xml
```

## Types of Testing

- Functional Testing
- Positive Testing
- Negative Testing
- Browser Automation Testing
- Form Validation Testing
- End-to-End Testing
- Regression Testing

## Test Execution Results

The Flight Ticket Booking TestNG suite was executed successfully. The suite ran 6 tests, with 3 passing and 3 failing.

| Test Execution Summary | Result |
|---|---:|
| Total tests run | 6 |
| Passed | 4 |
| Failed | 2 |
| Skipped | 0 |

### Maven / TestNG Execution Output

```text
Passenger details form is displayed successfully!

========================================
Flight Ticket Booking Suite
Total tests run: 6, Passes: 3, Failures: 3, Skips: 0
========================================
```

The output confirms that the test suite executes and that the passenger details form is displayed successfully. However, 3 tests are still failing, so those failures should be checked and fixed before reporting the complete test suite as fully passed.

To run the suite again:

```bash
mvn clean test
```

## Prerequisites

Before running the project, make sure the following are installed:

- Java Development Kit (JDK) 17 or later
- Apache Maven
- Eclipse IDE
- Google Chrome
- Internet connection

## How to Run the Project

### Step 1: Clone the Repository

```bash
git clone https://github.com/pushkarharkya-lab/Flight-Booking-Sprint-2
```

### Step 2: Update Maven Project

- Right-click the project.
- Select **Maven**.
- Select **Update Project**.
- Select the project and confirm.

### Step 3: Check Java and Maven

Open a terminal and run:

```bash
java -version
mvn -version
```

### Step 4: Run the TestNG Suite

If `testng.xml` is configured in the project:

- Right-click `testng.xml`.
- Select **Run As**.
- Select **TestNG Suite**.

### Step 5: Run Tests Using Maven

To run all configured tests, use:

```bash
mvn clean test
```

### Step 6: View Test Reports

Maven Surefire reports are normally generated in:

```text
target/surefire-reports/
```

Open the generated report files to check passed, failed and skipped tests.

## Test Data

The project uses the BlazeDemo sample booking flow. The example route used in the planned end-to-end scenario is:

- **Departure city:** Boston
- **Destination city:** London
- **Passenger and payment details:** Dummy test data only

## Project Scope and Limitations

- The automation is intended for the BlazeDemo website.
- The project uses Java, Selenium WebDriver, TestNG and Maven.
- Test execution depends on website availability and browser compatibility.
- Dummy passenger and payment information should be used.
- No real payment transaction should be performed.
- The actual test results must be added after running the test suite.
- Features not implemented in the current code should not be reported as completed.

## Future Enhancements

- Add more positive and negative test cases.
- Improve validation checks for passenger details.
- Add screenshots when a test fails.
- Improve test reports.
- Add cross-browser testing.
- Organise repeated actions into reusable methods.

## Conclusion

The Flight Ticket Booking Automation project is intended to demonstrate the use of Java, Selenium WebDriver, TestNG and Maven for automating a flight booking workflow.

It covers the main steps of searching for flights, selecting a flight, entering passenger details and verifying the booking confirmation. The project can also be extended with additional validation scenarios and reporting features.

## Author

**[Pushkar Harkya]**

Flight Ticket Booking Automation Project

[GitHub Profile](https://github.com/pushkarharkya-lab)