package pages;

import Basepages.BasePage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class LogInPage extends BasePage {

        @FindBy(linkText = "Log In") private WebElement LoginButton;
        @FindBy(xpath = "//input[@name='email']") private WebElement emailField;
        @FindBy(xpath = "//button[@class='css-hsv6bp']") private WebElement continueAfterEmail;
        @FindBy(xpath = "//input[@name='password']") private WebElement passwordField;
        @FindBy(xpath = "//button[@data-e2e='login-form-submit-button']") private WebElement SubmitAfterPassword;

        public LogInPage(WebDriver driver){
            super(driver);
        }

    @Override
    public boolean isAt() {
        return false;
    }

    public void clickLoginButton(){
            this.LoginButton.click();
        }

        public void enterEmailId(){
            this.emailField.sendKeys("sdahiwale12@gmail.com");
            this.continueAfterEmail.click();
        }

        public void enterPassword(){
            this.passwordField.sendKeys("Start123+");
            this.SubmitAfterPassword.click();
        }

}
