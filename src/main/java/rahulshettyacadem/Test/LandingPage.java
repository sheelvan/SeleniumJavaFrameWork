package rahulshettyacadem.Test;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.rahulshettyacademy.AbstractComponents.AbstractComponents;

public class LandingPage extends AbstractComponents {

    WebDriver driver;
    public LandingPage(WebDriver driver)
    {
        super(driver);
        this.driver=driver;
        PageFactory.initElements(driver,this);
    }

    @FindBy(id="userEmail")
    WebElement userEmails;

    @FindBy(id="userPassword")
    WebElement passWordEleme;

    @FindBy(id="login")
    WebElement submitButton;

    @FindBy(css="[class*='flyInOut']")
    WebElement errorMessage;

    public ProductCatalogue LoginAppliction(String email, String password){
        userEmails.sendKeys(email);
        passWordEleme.sendKeys(password);
        submitButton.click();

        ProductCatalogue productCatalogue = new ProductCatalogue(driver);
        return productCatalogue;
    }

    public String getErrorMessage(){
        waitForWebElementToAppear(errorMessage);
        errorMessage.getText();
        return errorMessage.getText();
    }

    public void goTo(){
        driver.get("https://rahulshettyacademy.com/client/#/auth/login");
    }

}

