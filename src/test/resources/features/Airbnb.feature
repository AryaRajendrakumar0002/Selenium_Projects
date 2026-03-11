Feature: UI Testing Of Airbnb Application
#  Background:
#    Given  user navigates into url"https://www.airbnb.co.in/homes?c=.pi0.pk22323507540_179008573169&gad_source=1&gad_campaignid=22323507540&gbraid=0AAAAADz55Ln1j9U62B9LDVJXK8MKqOujO&gclid=EAIaIQobChMIzvnH34WMjgMVd5tLBR14LRYJEAAYASAAEgJVKvD_BwE"
#    Then the popup come it should handle successfully


  @air_001
    Scenario: Verify whether the logo is displayed or not in the homepage of airbnb application
    Given  user navigates into url"https://www.airbnb.co.in/homes?c=.pi0.pk22323507540_179008573169&gad_source=1&gad_campaignid=22323507540&gbraid=0AAAAADz55Ln1j9U62B9LDVJXK8MKqOujO&gclid=EAIaIQobChMIzvnH34WMjgMVd5tLBR14LRYJEAAYASAAEgJVKvD_BwE"
    Then the popup come it should handle successfully
    Then checks whether the airbnb logo is displayed or not
    Then user close the browser

      @air_002
      Scenario: Verify whether the search button is visible in the home page of airbnb application
      Then user verifies the visibility of search button

      @air_003
      Scenario: Verify user can able to see the top navigation bar for home,experiences and services and check whether the user is able to navigate to the experiences and services bars.
        Then user verifies the visibility of services and experiences navigation bars and their clickability

     @air_004
     Scenario: check whether user is able to click the hamburger menu on upper right corner of home page