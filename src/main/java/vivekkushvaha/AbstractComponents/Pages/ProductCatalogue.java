package vivekkushvaha.AbstractComponents.Pages;

import vivekkushvaha.AbstractComponents.AbstractComponent;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import java.util.List;

public class ProductCatalogue extends AbstractComponent {
     WebDriver driver;

    public ProductCatalogue(WebDriver driver){
        super(driver);
        this.driver = driver;
        //PageFactory.initElements(driver,this);
    }


    By addToCart = By.xpath(".//button[2]");


    @FindBy(xpath = "//section[@id='products']/descendant::div[@class='row']/div")
    List<WebElement> allProducts;

    @FindBy(css = ".toast-message")
    WebElement toastFindBy;

    @FindBy(xpath = "//section[@id='products']/descendant::div[@class='row']/div")
    WebElement productBy;

    @FindBy(xpath = "//button[@routerlink='/dashboard/myorders']")
    WebElement orderBtn;




    // Action methods--------------------------------------------------------------------------------------------
    public List<WebElement> getAllProducts(){
        waitUntilAppear(productBy);
        return allProducts;
    }

    public WebElement getProduct( String productName){
        return  getAllProducts().stream()
                .filter(p->p.findElement(By.tagName("h5"))
                        .getText().equalsIgnoreCase(productName))
                .findFirst()
                .orElse(null);
    }

    public CartPage addProductToCart(String product) throws InterruptedException {
        WebElement prod = getProduct(product);
        prod.findElement(addToCart).click();
        waitUntilAppear(toastFindBy);
        waitUnltilDisappear(toastFindBy);
        cartBtn();
        return new CartPage(driver);
    }

    public OrderPage orderMethod(){
        orderBtn.click();
        return new OrderPage(driver);
    }
}
