Feature: Checkout functionality

Background:
  Given I am logged in successfully

@setup
Scenario: Add checkout information and complete purchase
  Given I am on the checkout page
  When I add checkout information
  And I click on the checkout button
  Then my purchase should be completed
