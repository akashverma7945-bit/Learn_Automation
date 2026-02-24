package StepDefinitions;

import io.cucumber.java.en.*;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

public class FormTest {

    WebDriver driver;

    @Given("User opens the demo form page")
    public void user_opens_the_demo_form_page() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://testing.qaautomationlabs.com/form.php");
    }

    @When("User fills the form with {string} {string} {string} {string} {string} {string} {string} {string} {string}")
    public void user_fills_the_form(String firstName, String middleName, String lastName, String email, String password, String address, String city, String state, String pinCode) {

        driver.findElement(By.name("firstname")).sendKeys(firstName);
        driver.findElement(By.name("middlename")).sendKeys(middleName);
        driver.findElement(By.name("lastname")).sendKeys(lastName);
        driver.findElement(By.name("email")).sendKeys(email);
        driver.findElement(By.name("password")).sendKeys(password);
        driver.findElement(By.name("address")).sendKeys(address);
        driver.findElement(By.name("city")).sendKeys(city);
        driver.findElement(By.name("states")).sendKeys(state);
        driver.findElement(By.id("pincode")).sendKeys(pinCode);
    }

    @Then("User submits the form")
    public void user_submits_the_form() {
        driver.findElement(By.xpath("//*[@id='userForm']/button")).click();
    }

    @Then("User should see a Form submitted successfully message")
    public void user_should_see_a_success_message() {

        String actualMessage = driver.findElement(By.id("message")).getText();
        String expectedMessage = "Form submitted successfully";
        Assert.assertEquals(actualMessage, expectedMessage);
    }
}
