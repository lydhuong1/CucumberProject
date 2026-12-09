package pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import utils.CommonMethods;

public class LoginPage {

    @FindBy(name = "username")
    public WebElement usernameField;

    @FindBy(name="password")
    public WebElement passwordField;

    @FindBy(xpath = "//button[@type='submit']")
    public WebElement loginBtn;

    @FindBy(xpath = "//span[@class='oxd-text oxd-text--span oxd-input-field-error-message oxd-input-group__message']")
    public WebElement errorMsg;

    @FindBy(xpath = "//p[contains(@class,'oxd-text oxd-text--p oxd-alert-content-text')]")
    public WebElement alertMsg;


    public LoginPage(){
        PageFactory.initElements(CommonMethods.driver,this);
    }


}
