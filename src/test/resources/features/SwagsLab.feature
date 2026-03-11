Feature: UI Testing of SwagsLab Application


    @TC_001_002_003
    Scenario:Verify the visibility of expected web elements in homepage
    Given user will navigate to the url "https://www.saucedemo.com/v1/"
    Then user checks whether the logo,loginbutton and robot image is displayed or not
    Then user closes the browser


    @TC_004
    Scenario Outline: Verify whether the user reaches products page after successful login
    Given user will navigate to the url "https://www.saucedemo.com/v1/"
    Then user enters  Swagsusername "<username>" and Swagspassword "<password>"
    Then user closes the browser

        Examples:
            | username      | password     |  |
            | standard_user | secret_sauce |  |

    @TC_005
    Scenario: Verify the swagsLab logo after successful login
    Given user will navigate to the url "https://www.saucedemo.com/v1/"
    Then user enters  Swagsusername "<username>" and Swagspassword "<password>"
    And user checks the logo after successful login
    Then user closes the browser

    @TC_006
    Scenario: Verify the user is able to see the 'hamburger menu' on upper left corner of products page
    Given user will navigate to the url "https://www.saucedemo.com/v1/"
    Then user enters  Swagsusername <"standard_user"> and Swagspassword <"secret_sauce">
    Then user checks the visibility of hamburger menu
    Then user closes the browser


