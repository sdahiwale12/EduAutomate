package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

public class DashboardPage extends BaseClass{

    By personalisedMsg = By.xpath("//div[@data-testid='personalized-welcome-message']/h1/span");
    By userAvatar = By.xpath("//div[@data-testid='user-avatar']");
    By logoutBtn = By.xpath("//button[@data-track-component='logout_btn']");

    public String verifyUserName(){
        WebElement personalMsg = driver.findElement(personalisedMsg);
        String username = personalMsg.getText();                        //"Welcome, Sahil!"
        String[] words = username.split(",");                     //["Welcome", " Sahil!"]
        String nameWithPunct = words[1].trim();                         //"Sahil!"
        String name = nameWithPunct.replace("!","");   //"Sahil
        return name;
    }

    public void logout(){
        driver.findElement(userAvatar).click();
        driver.findElement(logoutBtn).click();
    }

}
