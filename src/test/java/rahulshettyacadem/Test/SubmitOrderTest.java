package rahulshettyacadem.Test;

import org.junit.Assert;
import org.junit.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.rahulshetty.TestCompnents.BaseTest;
import org.testng.annotations.BeforeMethod;

import java.io.IOException;
import java.time.Duration;
import java.util.List;

public class SubmitOrderTest extends BaseTest {
    @Test
            public void submitOrder() throws IOException {

        String productName="ZARA COAT 3";
        LandingPage landingPage = launchApplication();

        ProductCatalogue productCatalogue=  landingPage.LoginAppliction("sheelu@gmail.com","Basavaraj@123");
        List<WebElement>products =productCatalogue.getProductList();

        productCatalogue.addProductToCart(productName);
        cartPage cartPage =productCatalogue.gotoCartPage();


        Boolean match = cartPage.VerifyProductDisplay(productName);

        Assert.assertTrue(match);
        CheckoutPage checkoutPage=cartPage.goToCheckoutPage();
        checkoutPage.selectCountry("india");
        ConfirmationPage confirmationPage= checkoutPage.submitOrder();


        String confirmMessage = confirmationPage.getConfirmationMessage();
        confirmMessage.equalsIgnoreCase(confirmMessage);
        Assert.assertEquals(confirmMessage,"THANKYOU FOR THE ORDER.");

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
