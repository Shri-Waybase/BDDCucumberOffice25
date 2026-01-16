package StepDefinitions;

import io.cucumber.java.PendingException;
import io.cucumber.java.en.*;
import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.ArrayList;

public class LoginSD {
    WebDriver driver;

    @Given("The user is on the login page")
    public void the_user_is_on_the_login_page()
    {
         driver = new ChromeDriver();
         driver.get("https://stock.scriptinglogic.in/");
         driver.manage().window().maximize();
    }
    @When("The user enters valid username and password")
    public void the_user_enters_valid_username_and_password()
    {
        driver.findElement(By.id("login-username")).sendKeys("admin");
        driver.findElement(By.id("login-password")).sendKeys("admin");
    }
    @When("The user clicks on the login button")
    public void the_user_clicks_on_the_login_button()
    {
        driver.findElement(By.name("submit")).click();
    }
    @Then("The application dashboard is visible")
    public void the_application_dashboard_is_visible()
    {
        String expectedResult = "POSNIC - Dashboard";
        String actualResult = driver.getTitle();
        Assert.assertEquals("This is not a dashboard.",expectedResult, actualResult);
        driver.quit();
    }

    @When("The user enters invalid username and password")
    public void theUserEntersInvalidUsernameAndPassword()
    {
        driver.findElement(By.id("login-username")).sendKeys("admin1");
        driver.findElement(By.id("login-password")).sendKeys("admin1");
    }

    @Then("The user gets error message")
    public void theUserGetsErrorMessage()
    {
        String expectedErrorResult = "Wrong Username or Password";
        String actualErrorResult = driver.findElement(By.xpath("//div[text()=\"Wrong Username or Password\"]")).getText();
        Assert.assertEquals("This is a dashboard.",expectedErrorResult, actualErrorResult);
        driver.quit();

    }

    @When("The user enters blank username and password")
    public void theUserEntersBlankUsernameAndPassword()
    {
        driver.findElement(By.id("login-username")).sendKeys("");
        driver.findElement(By.id("login-password")).sendKeys("");
    }


    @Then("The user gets two error message")
    public void theUserGetsTwoErrorMessage()
    {
        ArrayList<String> expectedErrorList = new ArrayList<>();
        expectedErrorList.add("Please enter a username".toUpperCase());
        expectedErrorList.add("Please provide a password".toUpperCase());

        ArrayList<String> actualErrorList = new ArrayList<>();

        String actualUserError = driver.findElement(By.xpath("//label[text()=\"Please enter a username\"]")).getText();
        String actualPassError = driver.findElement(By.xpath("//label[text()=\"Please provide a password\"]")).getText();

        actualErrorList.add(actualUserError);
        actualErrorList.add(actualPassError);
        Assert.assertEquals("This is a dashboard.",expectedErrorList, actualErrorList);
        driver.quit();

    }

    @When("The user clicks on the forgot password link")
    public void theUserClicksOnTheForgotPasswordLink()
    {
        driver.findElement(By.xpath("//a[text()='Forgot your password?']")).click();
    }

    @And("The user enters movie name on forgot password screen")
    public void theUserEntersMovieNameOnForgotPasswordScreen()
    {
        driver.findElement(By.id("name")).sendKeys("Border");
    }
    @Then("The user clicks on the submit button")
    public void theUserClicksOnTheSubmitButton()
    {
        driver.findElement(By.xpath("//input[@name='submit']")).click();
        String expected="Answer Is Wrong";
        String actual = driver.findElement(By.xpath("//p[normalize-space()='Answer Is Wrong']")).getText();
        Assert.assertEquals("Can't reset password",expected, actual);
        driver.quit();
    }
}
