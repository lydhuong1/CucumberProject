package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import utils.CommonMethods;

import java.util.List;

public class AddEmployeePage {

    @FindBy(xpath = "//a[@href='/web/index.php/pim/viewPimModule']")
    public WebElement dashboardPIM;

    @FindBy(xpath = "//button[@class='oxd-button oxd-button--medium oxd-button--secondary']")
    public WebElement addBtn;

    @FindBy(name = "firstName")
    public WebElement firstNameField;

    @FindBy(name = "lastName")
    public WebElement lastNameField;

    @FindBy(xpath = "//button[@type='submit']")
    public WebElement saveBtn;

    @FindBy(xpath = "//span[@class='oxd-text oxd-text--span oxd-input-field-error-message oxd-input-group__message']")
    public WebElement errorMsg;

    @FindBy(xpath = "(//input[@placeholder='Type for hints...'])[1]")
    public WebElement searchEmployeeName;

    @FindBy(xpath = "//button[@type='submit']")
    public WebElement searchBtn;


    public boolean findEmployee(String firstName, String lastName) {
        while (true) {
            List<WebElement> rows = CommonMethods.driver.findElements(By.xpath("//div[@role='row']"));
            for(int i =0;i<rows.size();i++) {
                try {
                    String rowText = rows.get(i).getText();
                    if (rowText.contains(firstName) && rowText.contains(lastName)) {
                        System.out.println("Employee found: " + firstName + " " + lastName);
                        return true;
                    }
                } catch (StaleElementReferenceException e) {
                    //Table refreshed, get the rows again
                    rows = CommonMethods.driver.findElements(By.xpath("//div[@role='row']"));
                    i--;
                }
            }
            //If employee isn't on current page,
            //find and click Next
            WebElement nextBtn = CommonMethods.driver.findElement(By.xpath("//button[normalize-space()='Next']"));
            if(!nextBtn.isEnabled()){
                return false;
            }
            nextBtn.click();
        }
    }

    public AddEmployeePage(){
        PageFactory.initElements(CommonMethods.driver,this);
    }
}
