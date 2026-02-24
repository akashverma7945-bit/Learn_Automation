Feature: Demo Form Automation
  @FormTest
  Scenario Outline: Form fill with valid data
    Given User opens the demo form page
    When User fills the form with "<firstName>" "<middleName>" "<lastName>" "<email>" "<password>" "<address>" "<city>" "<state>" "<pinCode>"
    Then User submits the form
    Then User should see a Form submitted successfully message

    Examples:
      | firstName | middleName | lastName | email                    | password   | address        | city     | state              | pinCode |
      | Rahul     | Kumar      | Verma    | rahul.verma@test.com     | Rahul@123  | 21 MG Road     | Indore   | Madhya Pradesh     | 452001  |
      | Neha      | Rani       | Sharma   | neha.sharma@test.com     | Neha@456   | 45 Park Street | Kolkata  | West Bengal        | 700016  |
      | Aman      | Singh      | Chauhan  | aman.chauhan@test.com    | Aman@789   | 12 Sector 18   | Noida    | Uttar Pradesh      | 201301  |

