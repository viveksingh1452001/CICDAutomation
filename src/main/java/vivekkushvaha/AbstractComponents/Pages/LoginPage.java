package vivekkushvaha.AbstractComponents.Pages;

import vivekkushvaha.AbstractComponents.AbstractComponent;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class LoginPage extends AbstractComponent {

     WebDriver driver;
    public LoginPage(WebDriver driver){
        super(driver);
        this.driver = driver;
        //PageFactory.initElements(driver,this);
    }

    @FindBy(id="userEmail")
    private WebElement userName;

    @FindBy(id="userPassword")
    private WebElement password;

    @FindBy(id="login")
    private WebElement loginBtn;


    @FindBy(css="[class*='flyInOut']")
    private WebElement errorMessage;

    private void inputUserName(String username){
        this.userName.sendKeys(username);
    }
    private void inputPassword(String password){
        this.password.sendKeys(password);
    }
    private void submitButton(){
        loginBtn.click();
    }

    public ProductCatalogue inputLoginPage(String username, String pass){
        inputUserName(username);
        inputPassword(pass);
        submitButton();
        return new ProductCatalogue(driver);
    }

    public String getError(){
        waitUntilAppear(errorMessage);
        return errorMessage.getText();
    }
}
