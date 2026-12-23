package vivekkushvaha.AbstractComponents.Pages;


import vivekkushvaha.AbstractComponents.AbstractComponent;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class ConfirmationPage extends AbstractComponent {
    WebDriver driver;

    public ConfirmationPage(WebDriver driver){
        super(driver);
        this.driver = driver;
    }

    @FindBy(xpath = "//td/h1[text()=' Thankyou for the order. ']")
    WebElement ConfirmedText;

    public String getConfirmationText(){
        return ConfirmedText.getText();
    }
    public String checkConfirmationOrder(){
        waitUntilAppear(ConfirmedText);
        return getConfirmationText();
    }


}
