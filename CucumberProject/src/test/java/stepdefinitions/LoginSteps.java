package stepdefinitions;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import utils.CommonMethods;
import utils.PageInitializer;

import java.time.Duration;

public class LoginSteps extends CommonMethods {




    @Given("user is able to access HRM portal")
    public void user_is_able_to_access_hrm_portal() {
        // Write code here that turns the phrase above into concrete actions
        /*driver = new ChromeDriver();
        driver.get("https://syntaxhrm.com/");
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.manage().window().maximize();*/
    }
    @When("user attempts to log in with an empty username field")
    public void user_attempts_to_log_in_with_an_empty_username_field() {
        // Write code here that turns the phrase above into concrete actions

        /*WebElement usernameField = driver.findElement(By.name("username"));
        WebElement password = driver.findElement(By.name("password"));
        usernameField.sendKeys("");
        password.sendKeys("Hrm_user@123");*/
        sendText("", PageInitializer.loginPage.usernameField);
        sendText("Hrm_user@123", PageInitializer.loginPage.passwordField);


    }
    @When("user clicks login button")
    public void user_clicks_login_button() {
        //WebElement loginButton = driver.findElement(By.xpath("//button[@type='submit']"));
        clickBtn(PageInitializer.loginPage.loginBtn);


    }
    @Then("the system should display username error message stating {string}")
    public void the_system_should_display_username_error_message_stating(String string) {
        // Write code here that turns the phrase above into concrete actions
        //WebElement errorMsg = driver.findElement(By.xpath("//span[@class='oxd-text oxd-text--span oxd-input-field-error-message oxd-input-group__message']"));
        String expectedMessage = PageInitializer.loginPage.errorMsg.getText();
        System.out.println(expectedMessage);


    }
    @When("user attempts to log in with valid username and empty password")
    public void user_attempts_to_log_in_with_valid_username_and_empty_password() {
        // Write code here that turns the phrase above into concrete actions
        sendText("hrm_user",PageInitializer.loginPage.usernameField);
        sendText("", PageInitializer.loginPage.passwordField);
    }

    @When("user attempts to log in with invalid username or password")
    public void user_attempts_to_log_in_with_invalid_username_or_password() {
        // Write code here that turns the phrase above into concrete actions
        sendText("hrm", PageInitializer.loginPage.usernameField);
        sendText("Hrm_user@123", PageInitializer.loginPage.passwordField);

    }

    @Then("the system should display password error message stating {string}")
    public void the_system_should_display_password_error_message_stating(String string) {
        String expectedMessage = PageInitializer.loginPage.errorMsg.getText();
        System.out.println(expectedMessage);
    }

    @Then("user should see error message stating {string}")
    public void user_should_see_error_message_stating(String string) {
        // Write code here that turns the phrase above into concrete actions
        String alertMsg = PageInitializer.loginPage.alertMsg.getText();
        System.out.println(alertMsg);
    }



}
