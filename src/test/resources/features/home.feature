Feature: Home Page
  As a user,
  I want to browse the DemoBlaze store,
  so that I can buy a product.


  Scenario: Add a Samsung Galaxy S6 to Cart
    Given I am on the DemoBlaze home page
    When  I click the Samsung Galaxy S six
    And Press Add to Cart
    Then I should see the product was added to the cart
    And If I go to cart
    Then I should see the Samsung in the cart
