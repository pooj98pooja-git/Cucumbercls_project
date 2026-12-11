
Feature: MobilePurchase
@sanity
  #Scenario: Mobile Purchase with one dimensional list
   # Given User launch the browser
   # And User login into Flipkart page
   # When User select the mobile with one dimensional list
 #     | Realme |
  #    | Iphone |
   #   | Redmi  |
    #And User handle the product window
    #Then User validate the product

  #Scenario: Mobile Purchase with one dimensional Map
  #  Given User launch the browser
    #And User login into Flipkart page
   # When User select the mobile with one dimensional Map
   #   | phone  | iPhone |
   #   | Phone2 | Vivo   |
  #    | Phone3 | Redmi  |
 #   And User handle the product window
  #  Then User validate the product

  Scenario Outline: All mobiles
Given User launch the browser
   And User login into Flipkart page
  When User Searches the mobile "<phone>"
  And User handle the product window
  Then User validate the product

   Examples:
    | phone  |
     | iPhone |
    | Realme |
      | Redmi  |
