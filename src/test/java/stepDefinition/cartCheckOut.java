package stepDefinition;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pageObject.SauceDemoCheckOut_PO;

public class cartCheckOut {
    SauceDemoCheckOut_PO sauce_po = new SauceDemoCheckOut_PO();
    @Given("you access the saucedemo website")
    public void youAccessTheSaucedemoWebsite() {
        sauce_po.navigateToLoginPage();
    }

    @When("you enter the username")
    public void youEnterTheUsername() {
        sauce_po.setUsername();
    }

    @And("you enter the password")
    public void youEnterThePassword() {
        sauce_po.setPassword();
    }

    @And("clicking on login button")
    public void clickingOnLoginButton() {
        sauce_po.clickOnLoginButton();
    }

    @Then("home page should be displayed")
    public void homePageShouldBeDisplayed() {
        sauce_po.homePageDisplay();
    }

    @Given("you access the saucedemo home page")
    public void youAccessTheSaucedemoHomePage() {
        sauce_po.navigateToHomePage();
    }

    @When("add the first item into cart")
    public void addTheFirstItemIntoCart() {
        sauce_po.addFirstItemToCard();
    }

    @And("add the second item into card")
    public void addTheSecondItemIntoCard() {
        sauce_po.addSecondItemToCard();
    }

    @Then("the cart count should increment")
    public void theCartCountShouldIncrement() {
        sauce_po.checkCartCount(2);
    }

    @Given("you access the saucedemo cart page")
    public void youAccessTheSaucedemoCartPage() {
        sauce_po.navigatingToCheckOutPage();
    }

    @When("verify the items in the cart page")
    public void verifyTheItemsInTheCartPage() {
        sauce_po.twoItemsShouldBePresentInTheCard();
    }

    @And("remove one item from the cart")
    public void removeOneItemFromTheCart() {
        sauce_po.removeItemFromCard();
    }

    @Then("the cart count reduced by one")
    public void theCartCountReducedByOne() {
        sauce_po.checkCartCount(1);
    }


    @Given("you click on checkout button")
    public void youClickOnCheckoutButton() {
        sauce_po.clickOnCheckOutButton();
    }

    @When("enter the first name, last name and postal code")
    public void enterTheFirstNameLastNameAndPostalCode() {
        sauce_po.setFirstName_LastName_ZipCode();
    }

    @And("click on the continue button")
    public void clickOnTheContinueButton() {
        sauce_po.clickOnContinueButton();
    }

    @And("click on finish button")
    public void clickOnFinishButton() {
        sauce_po.clickOnFinishButton();
    }

    @Then("the page should redirect to the checkout complete page and show a success message")
    public void thePageShouldRedirectToTheCheckoutCompletePageAndShowASuccessMessage() {

    }




}
