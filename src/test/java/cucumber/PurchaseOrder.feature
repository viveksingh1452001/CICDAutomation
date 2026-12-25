#@tag
#  Feature: Purchase the order from E-commerce website
#
#    Background:
#      Given I landed on the E-commerce page
#
#  @tag1
#  Scenario Outline: Positive test of submitting the order
#    Given Logged In with the username <name> and password <password>
#    When I add product <productName> to cart
#    And Checkout <productName> and submit the order
#    Then "THANKYOU FOR THE ORDER." this message displayed on confirmation
#    Examples:
#        |            name           |     password      | productName       |
#        | "viveksingh123@gmail.com" | "Aeiouqwerty@123" | "ZARA COAT 3"     |
#        | "rajsingh123@gmail.com"   | "Aeiouqwerty@123" | "ADIDAS ORIGINAL" |
#
