Feature: Add to cart validation
  @AddtoCart
Scenario: Add to Cart
Given URL is launched and user is on home page
When user selects one category
Then all the products under that category should be displayed
When user clicks on a product
Then product details should be displayed
When user clicks on Add to cart button
Then product should be added to the cart
When user clicks on the view cart button
Then user should be directed to view cart screen and see the products


