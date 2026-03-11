Feature: OrangeHRM Login
  Example:With valid and invalid usernames and passwords

    @d1
    Scenario: Verify the login functionality
      #Given user navigate into url "https://opensource-demo.orangehrmlive.com/web/index.php/auth/login"
      Given user navigates into url "https://opensource-demo.orangehrmlive.com/web/index.php/auth/login"
      When user enters valid username <"Admin"> and password <"admin123">
      Then user clicks on loginbutton
      And checks whether the dashboard widget is visible or not
      Then user close the browser





