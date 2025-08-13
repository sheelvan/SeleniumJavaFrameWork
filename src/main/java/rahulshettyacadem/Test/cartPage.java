package rahulshettyacadem.Test;

//import com.sun.org.apache.xpath.internal.operations.Bool;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.rahulshettyacademy.AbstractComponents.AbstractComponents;

import java.util.List;

public class cartPage extends AbstractComponents {
    WebDriver driver;

    @FindBy(css=".totalRow button")
    WebElement checkOutEle;

    @FindBy(css=".cartSection h3")
    List<WebElement> productTitles;

    public cartPage(WebDriver driver){
        super(driver);
        PageFactory.initElements(driver,this);
        this.driver=driver;
    }

    public Boolean VerifyProductDisplay(String productName){
        Boolean match =productTitles.stream().anyMatch(cartProduct ->cartProduct.getText().equalsIgnoreCase(productName));
        return match;
    }

    public CheckoutPage goToCheckoutPage(){
        checkOutEle.click();
        return new CheckoutPage(driver);
    }


}
