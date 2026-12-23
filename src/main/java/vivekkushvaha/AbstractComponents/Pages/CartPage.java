package vivekkushvaha.AbstractComponents.Pages;

import vivekkushvaha.AbstractComponents.AbstractComponent;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import java.util.List;

public class CartPage extends AbstractComponent {
    WebDriver driver;
    public CartPage(WebDriver driver){
        super(driver);
        this.driver = driver;
        //PageFactory.initElements(driver,this);
    }

    @FindBy(css =".cart")
    List<WebElement> allProducts;

    @FindBy(xpath = "//button[text()='Checkout']")
     WebElement checkoutBtn;

    @FindBy(css=".cartSection h3")
    WebElement productNames;
    By checkBtnBy = By.xpath("//button[text()='Checkout']");

    public List<WebElement> getCartProducts(){
        waitUntilAppear(productNames);
        return allProducts;
    }

    public PaymentPage clickCheckOutBtn(){
            waitElementToBeClickable(checkBtnBy);
            checkoutBtn.click();
            return new PaymentPage(driver);
    }

    public boolean verifyCart(String name){
        boolean validatecartItem = getCartProducts().stream()
                .anyMatch(d->productNames.getText().equalsIgnoreCase(name));
        return validatecartItem;
    }

}
