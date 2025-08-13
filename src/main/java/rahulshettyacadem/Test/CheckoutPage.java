package rahulshettyacadem.Test;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.rahulshettyacademy.AbstractComponents.AbstractComponents;

public class CheckoutPage extends AbstractComponents {

    WebDriver driver;
    public CheckoutPage(WebDriver driver){
        super(driver);
        this.driver= driver;
        PageFactory.initElements(driver,this);
    }

    @FindBy(css="input[placeholder='Select Country']")
    WebElement country;

    @FindBy(css=".action__submit")
    WebElement submit;

    @FindBy(css=".ta-item:nth-of-type(2)")
    WebElement SelectCountry;

    public void selectCountry(String countryName){

        Actions a = new Actions(driver);
        a.sendKeys(country,countryName).build().perform();
        // wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".ta-results")));
        SelectCountry.click();
    }

    public ConfirmationPage submitOrder(){
        submit.click();
        return new ConfirmationPage(driver);
    }


}

