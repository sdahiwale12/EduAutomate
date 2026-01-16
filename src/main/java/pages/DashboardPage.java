package pages;

import Basepages.BasePage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class DashboardPage extends BasePage {

    @FindBy(xpath = "//div[@data-testid='personalized-welcome-message']/h1/span") private WebElement personalisedMsg;
    @FindBy(xpath = "//div[@data-testid='user-avatar']") private WebElement userAvatar;
    @FindBy(xpath = "//button[@data-track-component='logout_btn']") private WebElement logoutBtn;

    public DashboardPage(WebDriver driver){
        super(driver);
    }

    @Override
    public boolean isAt() {
        return false;
    }

    public String verifyUserName(){

        String username = this.personalisedMsg.getText();                        //"Welcome, Sahil!"
        String[] words = username.split(",");                     //["Welcome", " Sahil!"]
        String nameWithPunct = words[1].trim();                         //"Sahil!"
        String name = nameWithPunct.replace("!","");   //"Sahil
        return name;
    }

    public void logout(){
        this.userAvatar.click();
        this.logoutBtn.click();
    }

}
