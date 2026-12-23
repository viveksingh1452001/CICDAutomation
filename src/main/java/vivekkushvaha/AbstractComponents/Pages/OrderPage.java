package vivekkushvaha.AbstractComponents.Pages;

import vivekkushvaha.AbstractComponents.AbstractComponent;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import java.util.List;

public class OrderPage extends AbstractComponent {
    WebDriver driver;
    public OrderPage(WebDriver driver){
        super(driver);
        this.driver=driver;
    }

    @FindBy(css="tr[class*='ng-star'] td:nth-child(3)")
    List<WebElement> orderedProductName;

    public boolean verifyOrderPage(String product){
         boolean match = orderedProductName.stream().anyMatch(d->d.getText().equalsIgnoreCase(product));
         return match;
    }
}
