package rahulshettyacadem.Test;

import org.junit.Assert;
import org.junit.Test;
import org.openqa.selenium.WebElement;
import org.rahulshetty.TestCompnents.BaseTest;

import java.io.IOException;
import java.util.List;

public class LoginErrorValidation extends BaseTest {
    @Test
    public void submitOrder() throws IOException {
        String productName="ZARA COAT 3";
        LandingPage landingPage = launchApplication();

         landingPage.LoginAppliction("sheellu@gmail.com","Basavaraj@123");
        Assert.assertEquals("Incorrect email or Password" ,landingPage.getErrorMessage());


    }

    @Test
    public void ProductErrorValidtion() throws IOException {

        String productName = "ZARA COAT 3";
        LandingPage landingPage = launchApplication();

        ProductCatalogue productCatalogue = landingPage.LoginAppliction("karu@gmail.com", "Karu@1234");
        List<WebElement> products = productCatalogue.getProductList();

        productCatalogue.addProductToCart(productName);
        cartPage cartPage = productCatalogue.gotoCartPage();


        Boolean match = cartPage.VerifyProductDisplay("Zara-coat 33");

        Assert.assertFalse(match);
    }


}


//      USING FOR LOOP
//        List<WebElement> products = driver.findElements(By.cssSelector(".mb-3"));
//        for (WebElement product : products) {
//            String productName = product.findElement(By.xpath(".//b")).getText();
//            if (productName.equalsIgnoreCase("ZARA COAT 3")) {
//                // Example: Click "Add to Cart" button inside this product card
//                product.findElement(By.cssSelector(".card-body button:last-of-type")).click();
//                break; // Exit loop once found
//                }

//        USING FOr loop
//        Boolean match =false;
//        for(WebElement cartProduct : cartProducts){
//            if(cartProduct.getText().equalsIgnoreCase(productName));
//            match = true;
//            break;
//        }
//        Assert.assertTrue(match);
