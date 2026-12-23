package vivekkushvaha.AbstractComponents;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class AbstractComponent {
    WebDriver driver;
    protected WebDriverWait wait;

    public AbstractComponent(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
        wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    @FindBy(xpath = "//button[@routerlink='/dashboard/cart']")
    WebElement cartBtn;



    public void waitUntilAppear(WebElement locator) {
        wait.until(ExpectedConditions.visibilityOf(locator));
    }

    public void waitUnltilDisappear(WebElement locator) throws InterruptedException {
        Thread.sleep(1000);
        //wait.until(ExpectedConditions.invisibilityOf(locator));
    }

    public void waitElementToBeClickable(By locator) {
        wait.until(ExpectedConditions.elementToBeClickable(locator));
    }

    public void cartBtn() {
        cartBtn.click();
    }


}
