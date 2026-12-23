package vivekkushvaha;

import vivekkushvaha.AbstractComponents.Pages.CartPage;
import vivekkushvaha.AbstractComponents.Pages.ProductCatalogue;
import org.testng.Assert;
import org.testng.annotations.Test;
import vivekkushvaha.tests.TestComponents.BaseTest;

public class ErrorValidation extends BaseTest {

    @Test(groups={"ErrorHandling"}, retryAnalyzer = Retry.class)
    public void LoginErrorValidation() {
         login.inputLoginPage("rajsingh123@gmail.com","Aeiouqwerty@12");
        Assert.assertEquals("Incorrect email or password.",login.getError());
        //div[@aria-label='Incorrect email or password.']

    }

    @Test
    public void CartErrorvalidation() throws InterruptedException {
        String productName = "ZARA COAT 3";
        ProductCatalogue productCatalogue = login.inputLoginPage("rajsingh123@gmail.com","Aeiouqwerty@123");
        CartPage cartPage = productCatalogue.addProductToCart(productName);
        boolean match = cartPage.verifyCart(productName);
        Assert.assertTrue(match);
    }
}
