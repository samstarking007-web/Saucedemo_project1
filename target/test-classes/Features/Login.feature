Feature: User Login

  Scenario: Verify successful login

    Given user is on the login page
    When user enters valid username
    And user enters valid password
    And user clicks on login button
    Then user should be successfully logged in
    #Plain English Language gherkin
    
    Scenario: Verify Invalid Login 
