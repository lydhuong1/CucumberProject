package stepdefinitions;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.Assert;
import org.openqa.selenium.WebElement;
import pages.AddEmployeePage;
import utils.CommonMethods;
import utils.ConfigReader;
import utils.PageInitializer;

import java.time.Duration;
import java.util.List;

public class AddEmployeeSteps extends CommonMethods {

    @Given("user is able to access PIM dashboard")
    public void user_is_able_to_access_pim_dashboard() {
        sendText(ConfigReader.read("username"), PageInitializer.loginPage.usernameField);
        sendText(ConfigReader.read("password"), PageInitializer.loginPage.passwordField);
        clickBtn(PageInitializer.loginPage.loginBtn);
        clickBtn(PageInitializer.addEmployeePage.dashboardPIM);


    }

    @When("user clicks on Add button")
    public void user_clicks_on_add_button() {
        clickBtn(PageInitializer.addEmployeePage.addBtn);
    }

    @When("user enter all required fields")
    public void user_enter_all_required_fields() {
        sendText("AJanice", PageInitializer.addEmployeePage.firstNameField);
        sendText("Smith", PageInitializer.addEmployeePage.lastNameField);
        //clear(PageInitializer.addEmployeePage.employeeID);

    }

    @When("user clicks on Save button")
    public void user_clicks_on_save_button() throws InterruptedException {
        clickBtn(PageInitializer.addEmployeePage.saveBtn);
        Thread.sleep(2000);

    }

    @Then("employee {string} {string} is saved on record")
    public void employee_is_saved_on_record(String firstName, String lastName) {
        clickBtn(PageInitializer.addEmployeePage.dashboardPIM);
        clickBtn(PageInitializer.addEmployeePage.searchEmployeeName);
        sendText(firstName+" "+ lastName,PageInitializer.addEmployeePage.searchEmployeeName);
        clickBtn(PageInitializer.addEmployeePage.searchBtn);
        boolean found = PageInitializer.addEmployeePage.findEmployee(firstName, lastName);
            Assert.assertTrue("Employee not found" + firstName+" "+ lastName, found);

    }
    @When("user does not enter all required fields")
    public void user_does_not_enter_all_required_fields() {
        sendText("John",PageInitializer.addEmployeePage.firstNameField);
    }
    @Then("user gets error message")
    public void user_gets_error_message() {
        String errorMsg = PageInitializer.addEmployeePage.errorMsg.getText();
        System.out.println("Error message user gets when attempted to submit with missing required info: "+errorMsg);
    }

}