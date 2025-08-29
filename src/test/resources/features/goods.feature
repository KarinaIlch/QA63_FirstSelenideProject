@ui
Feature: goods

  Background:
    Given User is on Home Page
    When User clicks on Login icon
    And User enters valid data
    And User clicks on Anmelden button

  Scenario: Add first item from category to cart
    When User selects Mobel category
    And User select Sofas category
    And User select the first item from the list
    And User adds the item to the cart
    And User enterZipCode
    Then User verifies the item in the Cart

#    When — перша користувацька дія в цьому сценарії.
#    And — подальші дії.
#    Then — одна (або кілька через And) перевірка(и).