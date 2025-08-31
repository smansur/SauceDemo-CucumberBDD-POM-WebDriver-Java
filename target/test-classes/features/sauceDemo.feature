@demo
Feature: sauce demo ecommerce website checkout feature
  @login
  Scenario: Verify login into the sauce demo website
    Given you access the saucedemo website
    When you enter the username
    And you enter the password
    And clicking on login button
    Then home page should be displayed

  Scenario: Verify adding multiple items into cart
    Given you access the saucedemo home page
    When add the first item into cart
    And add the second item into card
    Then the cart count should increment

  Scenario: Verify the removing the one item from the cart page
    Given you access the saucedemo cart page
    When verify the items in the cart page
    And remove one item from the cart
    Then the cart count reduced by one

  Scenario: Verify checking out the cart items
    Given you click on checkout button
    When enter the first name, last name and postal code
    And click on the continue button
    And click on finish button
    Then the page should redirect to the checkout complete page and show a success message
