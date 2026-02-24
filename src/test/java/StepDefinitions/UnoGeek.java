package StepDefinitions;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class UnoGeek {
    WebDriver driver;
    String URL= "https://unogeeks.com/selenium-test-site/?utm_source=chatgpt.com";

    @Given("I am on the Unogeek homepage")
    public void i_am_on_the_unogeek_homepage() {
        System.out.println("Navigating to Unogeek homepage");
        driver= new ChromeDriver();
        driver.get(URL);

    }

    @When("I search for 'Github'")
    public void i_search_for_github() {
        System.out.println("Searching for 'Github'");
        // Code to perform search
//        driver.findElement(By.xpath("//*[@id=\"search-2\"]/form/label/input")).sendKeys("Github");
        WebElement searchbox= driver.findElement(By.xpath("//*[@id='search-2']/form/label/input"));
        searchbox.sendKeys("Github");
        searchbox.sendKeys(Keys.ENTER);
    }


    @Then("I should see results related to 'Github'")
    public void i_should_see_results_related_to_github() {
        System.out.println("Verifying search results for 'Github'");
        // Code to verify search results
        String expectedTitle = "GitHub";
        String actualTitle = driver.getTitle();
        if (actualTitle.contains(expectedTitle)) {
            System.out.println("Test Passed");
        } else {
            System.out.println("Test Failed");
        }
    }
}
