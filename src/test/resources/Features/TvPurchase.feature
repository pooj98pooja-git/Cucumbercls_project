Feature: TV Purchase 

Background:

    Given User launch the browser
    And User login into Flipkart page
    @smoke
Scenario: Samsung Tv Purchase

    When User Search the TV
    And User handle the product window
    Then User validate the product
    @sanity
     Scenario: TV Purchase with one dimensional list
    When User select the mobile with one dimensional list
      | Realme |
      | Iphone |
      | Redmi  |
    And User handle the product window
   Then User validate the product