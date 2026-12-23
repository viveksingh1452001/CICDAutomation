package vivekkushvaha.stepDefinitions;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;
import vivekkushvaha.AbstractComponents.Pages.*;
import vivekkushvaha.tests.TestComponents.BaseTest;

import java.io.IOException;

public class StepDefinitionImp extends BaseTest {
    LoginPage login;
    ProductCatalogue productCatalogue;
    CartPage cartPage;
    PaymentPage paymentPage;
    ConfirmationPage confirmationPage;
    String country = "india";

    @Given("I landed on the E-commerce page")
    public void I_landed_on_the_Ecommerce_page() throws IOException {
        landingPage();
    }

    @Given("^Logged In with the username (.+) and password (.+)$")
    public void loggedIN_username_and_password(String username, String password){
         productCatalogue = login.inputLoginPage(username,password);
    }

    @When("^I add product (.+) to cart$")
    public void I_add_product_to_cart(String product) throws InterruptedException {
         cartPage = productCatalogue.addProductToCart(product);

    }

    @And("Checkout (.+) and submit the order")
    public void submit_the_order(String product){
        boolean match = cartPage.verifyCart(product);
        Assert.assertTrue(match);
        paymentPage = cartPage.clickCheckOutBtn();
    }

    @Then("{string} this message displayed on confirmation")
    public void confirmation_message(String msg){
        confirmationPage = paymentPage.selectPaymentMethod(country);
        Assert.assertEquals(confirmationPage.checkConfirmationOrder(),msg);
    }
}
