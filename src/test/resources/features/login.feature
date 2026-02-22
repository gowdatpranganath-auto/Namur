Feature: Login Feature

  Scenario: User logs into Namur app successfully
    Given User launches the app
    When User accepts permission if prompted
    And User clicks Google sign in
    Then User should see the dashboard