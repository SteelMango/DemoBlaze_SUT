Feature: Home Page
  As a user,
  I want to browse the DemoBlaze store,
  so that I can buy a product.


  Scenario: Add a Samsung Galaxy S6 to Carts
    Given I am on the DemoBlaze home pages
    When  I click the Samsung Galaxy S sixs
    And Press Add to Carts
    Then I should see the product was added to the carts
    And If I go to carts
    Then I should see the Samsung in the carts
