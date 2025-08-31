package pageObject;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.testng.Assert;
import utils.GlobalVars;

import java.util.List;

public class SauceDemoCheckOut_PO extends Base_PO{
    public SauceDemoCheckOut_PO(){
        super();
    }
    private @FindBy(id = "user-name") WebElement username;
    private @FindBy(id = "password") WebElement password;
    private @FindBy(id = "login-button") WebElement loginButton;
    private @FindBy(xpath = "//span[@class='shopping_cart_badge']") WebElement cartIcon;
    private @FindBy(xpath = "//div[@class='app_logo']") WebElement homePageHeader;
    private @FindBy(xpath = "(//button[text()='Add to cart'])[1]") WebElement firstItemToBeAddedToCart;
    private @FindBy(xpath = "(//button[text()='Add to cart'])[1]") WebElement secondItemToBeAddedToCart;
    private @FindBy(xpath = "//span[@class='shopping_cart_badge']") WebElement cartCount;
    private @FindBy(xpath = "//div[@class='cart_quantity']") List<WebElement> cartItems;
    private @FindBy(xpath =  "(//button[@class='btn btn_secondary btn_small cart_button'])[1]")
    WebElement itemToRemoveFromCart;
    private @FindBy(id="checkout") WebElement checkOutButton;
    private @FindBy(id = "first-name") WebElement firstName;
    private @FindBy(id = "last-name") WebElement lastName;
    private @FindBy(id = "postal-code") WebElement zipCode;
    private @FindBy(name = "continue") WebElement continueButton;
    private @FindBy(name = "finish") WebElement finishButton;
    private @FindBy(tagName = "h2") WebElement successMessageInfo;
    private @FindBy(xpath = "//div[@class='complete-text']") WebElement orderMessageInfo;

    public void navigateToLoginPage(){
        navigateToUrl(GlobalVars.sauceDemo_Url);
    }
    public void setUsername(){
        sendKey(username, GlobalVars.username);
    }
    public void setPassword(){
        sendKey(password, GlobalVars.password);
    }
    public void clickOnLoginButton(){
        waitForElementAndClick(loginButton);
    }
    public void homePageDisplay(){
        waitForPageToLoad(homePageHeader, GlobalVars.getSauceDemo_HomePage_Url);
    }
    public void navigateToHomePage(){
        navigateToUrl(GlobalVars.getSauceDemo_HomePage_Url);
    }
    public void addFirstItemToCard(){
        waitForElementAndClick(firstItemToBeAddedToCart);
    }
    public void addSecondItemToCard(){
        waitForElementAndClick(secondItemToBeAddedToCart);
    }
    public void checkCartCount(int num){
        Assert.assertEquals(Integer.parseInt(cartCount.getText()), num);
    }
    public void navigatingToCheckOutPage(){
        waitForElementAndClick(cartCount);
    }
    public void twoItemsShouldBePresentInTheCard(){
        Assert.assertEquals(cartItems.size(), 2);
    }
    public void removeItemFromCard(){
        waitForElementAndClick(itemToRemoveFromCart);
    }
    public void clickOnCheckOutButton(){
        waitForElementAndClick(checkOutButton);
    }
    public void setFirstName_LastName_ZipCode(){
        sendKey(firstName, "Brett");
        sendKey(lastName, "Lee");
        sendKey(zipCode, "546821");
    }
    public void clickOnContinueButton(){
        waitForElementAndClick(continueButton);
    }
    public void clickOnFinishButton(){
        waitForElementAndClick(finishButton);
    }
    public void verifySuccessMessage(){
        Assert.assertEquals(successMessageInfo.getText(), "Thank you for your order!");
        Assert.assertEquals(orderMessageInfo.getText(), "Your order has been dispatched, and will arrive just as fast as the pony can get there!");
        waitForPageToLoad(orderMessageInfo, GlobalVars.checkOut_Complete_page_Url);
    }
}
