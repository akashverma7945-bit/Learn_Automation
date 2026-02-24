package StepDefinitions;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;


import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class PracticeLogin {
    WebDriver driver;
    String URL= "https://practicetestautomation.com/practice-test-login/";

    @Given("the user is on the Practice login page")
    public void the_user_is_on_the_Practice_login_page() {
        System.out.println("Navigating to Practice login page");
        driver= new ChromeDriver();
        driver.get("https://practicetestautomation.com/practice-test-login/");
    }


    @When("the user enters valid username and password")
    public void the_user_enters_valid_username_and_password() {
        System.out.println("Entering valid username and password");
        // Code to enter username and password
        driver.findElement(By.id("username")).sendKeys("student");
        driver.findElement(By.id("password")).sendKeys("Password123");
    }



    @And("clicks the login button")
    public void clicks_the_login_button() {
        System.out.println("Clicking the login button");
        // Code to click the login button
        driver.findElement(By.id("submit")).click();
    }


    @Then("the user should be redirected to the Website homepage")
    public void the_user_should_be_redirected_to_the_Website_homepage() {
        System.out.println("Verifying redirection to Website homepage");
        // Code to verify redirection
        String expectedUrl = "Logged In Successfully";
        String actualUrl = driver.findElement(By.xpath("//h1[@class='post-title']")).getText();
        String actualURL = driver.getCurrentUrl();
        String expectedURL = "https://practicetestautomation.com/logged-in-successfully/";
        if (actualURL.equals(expectedURL)) {
            System.out.println("Test Passed");
        } else {
            System.out.println("Test Failed");
        }
        if (actualUrl.equals(expectedUrl)) {
            System.out.println("Test Passed");
        } else {
            System.out.println("Test Failed");
        }
    }

}

