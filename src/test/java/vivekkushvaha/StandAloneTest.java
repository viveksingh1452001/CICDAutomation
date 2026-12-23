package vivekkushvaha;

import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import vivekkushvaha.AbstractComponents.Pages.*;
import vivekkushvaha.tests.TestComponents.BaseTest;

import java.io.IOException;
import java.util.HashMap;
import java.util.List;


public class StandAloneTest extends BaseTest {

    //String productName = "ZARA COAT 3";
    String country = "india";
    @Test(dataProvider = "loginData", groups={"purchase"})
    public void testing(HashMap<String,String> input) throws InterruptedException, IOException {


        ProductCatalogue productCatalogue = login.inputLoginPage(input.get("email"),input.get("password"));
        CartPage cartPage = productCatalogue.addProductToCart(input.get("product"));
        boolean match = cartPage.verifyCart(input.get("product"));
        Assert.assertTrue(match);
        PaymentPage paymentPage = cartPage.clickCheckOutBtn();
        ConfirmationPage confirmed = paymentPage.selectPaymentMethod(country);
        Assert.assertEquals(confirmed.checkConfirmationOrder(),"THANKYOU FOR THE ORDER.");
    }

    @Test(dependsOnMethods = {"testing"}, dataProvider = "loginData")
    public void OrderHistoryTest(HashMap<String,String>input){
        ProductCatalogue productCatalogue = login.inputLoginPage(input.get("email"),input.get("password"));
        OrderPage orderPage = productCatalogue.orderMethod();
        boolean match =orderPage.verifyOrderPage(input.get("product"));
        Assert.assertTrue(match,"Order not found in OrderPage");
    }



    @DataProvider(name="loginData")
    public Object[][] getData() throws IOException {


        String filePath = System.getProperty("user.dir")
                + "/src/test/java/vivekkushvaha/data/PurchaseOrder.json";

        System.out.println(filePath);
        List<HashMap<String,String>> data = getJsonToMap(filePath);
        return new Object[][]{{data.get(0)},{data.get(1)}};

    }



    //        HashMap<String, String> map = new HashMap<String, String>();
//        map.put("email","viveksingh123@gmail.com");
//        map.put("password","Aeiouqwerty@123");
//        map.put("product","ZARA COAT 3");
//
//        HashMap<String, String> map1 = new HashMap<String, String>();
//        map1.put("email","viveksingh123@gmail.com");
//        map1.put("password","Aeiouqwerty@123");
//        map1.put("product","ZARA COAT 3");

    // Method

//    @DataProvider(name = "loginData")
//    public Object[][] getData(Method method){
//
//        if(method.getName()=="testing" || method.getName()=="OrderHistoryTest"){
//            return new Object[][]{
//                    {"viveksingh123@gmail.com","Aeiouqwerty@123","ZARA COAT 3"},
//                    {"rajsingh123@gmail.com","Aeiouqwerty@123","ADIDAS ORIGINAL"}
//            };
//        }
//        else if(method.getName()=="LoginErrorValidation"){
//            return new Object[][]{
//                    {"dddf@gmail.com","Aeiouqwerty@123"},
//                    {"rajsingh123@gmail.com","cdjdhd"}
//            };
//        }
//        return null;
//
//    }
}
