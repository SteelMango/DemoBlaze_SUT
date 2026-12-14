Feature: DemoBlaze Home Page
  As a user,
  I want to browse the DemoBlaze store,
  so that I can buy a product/s.


  Scenario: Add a Samsung Galaxy S6 to the Cart
    Given On the DemoBlaze home page
    When Click the Samsung Galaxy S six
    And Add to Cart
    Then product was added to the cart
    And Go to cart
    Then Samsung Galaxy S six should be in the cart
