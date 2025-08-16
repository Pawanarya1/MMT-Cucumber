
Feature: flight Search

Background:
Given I am on landing page


Scenario: search Functionality
Given I am on homepage
When I search flights from Indore to Mumbai on August 24
Then I get the cheapest flight details 


