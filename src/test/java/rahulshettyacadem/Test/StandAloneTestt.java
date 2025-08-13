package rahulshettyacadem.Test;

import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class StandAloneTestt {
    public static void main(String[] args) {

        String productName="ZARA COAT 3";
        WebDriver driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.manage().window().maximize();
        driver.get("https://rahulshettyacademy.com/client/#/auth/login");

        LandingPage landingPage = new LandingPage(driver);
        driver.findElement(By.cssSelector("input[type='email']")).sendKeys("sheelu@gmail.com");
        driver.findElement(By.cssSelector("input[type='password']")).sendKeys("Basavaraj@123");
        driver.findElement(By.xpath("//input[@type=\"submit\"]")).click();
        List<WebElement> products = driver.findElements(By.cssSelector(".mb-3"));
        WebElement prod = products.stream().filter(product-> product.findElement(By.cssSelector("b")).getText().equals(productName)).findFirst().orElse(null);
        prod.findElement(By.cssSelector(".card-body button:last-of-type")).click();
        WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(5));
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("#toast-container")));
        wait.until(ExpectedConditions.invisibilityOf(driver.findElement(By.cssSelector(".ng-animating"))));
        driver.findElement(By.cssSelector("[routerlink='/dashboard/cart']")).click();
        List<WebElement> cartProducts = driver.findElements(By.cssSelector(".cartSection h3"));
        Boolean match =cartProducts.stream().anyMatch(cartProduct ->cartProduct.getText().equalsIgnoreCase(productName));
        Assert.assertTrue(match);
        driver.findElement(By.cssSelector(".totalRow button")).click();
        Actions a = new Actions(driver);
        a.sendKeys(driver.findElement(By.cssSelector("input[placeholder='Select Country']")),"india").build().perform();
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".ta-results")));
        driver.findElement(By.cssSelector(".ta-item:nth-of-type(2)")).click();
        driver.findElement(By.cssSelector(".action__submit")).click();
        String confirmMessage = driver.findElement(By.xpath("//h1[contains(text(),\"Thankyou for the order\")]")).getText();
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
