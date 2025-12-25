package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class LogInPage extends BaseClass{

        By LoginButton = By.linkText("Log In");
        By emailField = By.xpath("//input[@name='email']");
        By continueAfterEmail = By.xpath("//button[@class='css-hsv6bp']");
        By passwordField = By.xpath("//input[@name='password']");
        By SubmitAfterPassword = By.xpath("//button[@data-e2e='login-form-submit-button']");

        public void clickLoginButton(){
            driver.findElement(LoginButton).click();
        }

        public void enterEmailId(){
            driver.findElement(emailField).sendKeys("sdahiwale12@gmail.com");
            driver.findElement(continueAfterEmail).click();
        }

        public void enterPassword(){
            driver.findElement(passwordField).sendKeys("Start123+");
            driver.findElement(SubmitAfterPassword).click();
        }

}
