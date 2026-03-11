Feature: BisB Transactions

  Scenario: Verify whether the user is able to login BisB application
    Given user navigates to url "https://stagingvc.ebisb.com/"
    When user enters  username <"androiddemo"> and password <"1qaz!QAZ">
    Then user clicks on loginbutton of BisB login page
    And user clicks on proceed with sign in button
    Then user checks the dashboard widget is displayed or not