package vivekkushvaha.AbstractComponents.Pages;

import vivekkushvaha.AbstractComponents.AbstractComponent;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class PaymentPage extends AbstractComponent {
    WebDriver driver;

    public PaymentPage(WebDriver driver){
        super(driver);
        this.driver = driver;
    }

    @FindBy (xpath="//input[@placeholder='Select Country']")
    WebElement selectCountry;

    @FindBy (css="section button[class*='list-group-item']:last-of-type")
    WebElement dropdown;

    @FindBy(css="a[class*=btnn]")
    WebElement placeOrder;

    public ConfirmationPage selectPaymentMethod(String country){
        waitUntilAppear(selectCountry);
        selectCountry.sendKeys(country);
        dropdown.click();
        placeOrder.click();
        return new ConfirmationPage(driver);
    }

}
