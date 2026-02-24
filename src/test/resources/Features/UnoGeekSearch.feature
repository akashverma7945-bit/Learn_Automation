Feature: Unogeek Search Functionality

  @testGeek
  Scenario: Search for Github on Unogeek
    Given I am on the Unogeek homepage
    When I search for 'Github'
    Then I should see results related to 'Github'

