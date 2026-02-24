Feature: Practice Login Feature

  @test1
  Scenario: Successful login with valid credentials
    Given the user is on the Practice login page
    When the user enters valid username and password
    And clicks the login button
    Then the user should be redirected to the Website homepage



