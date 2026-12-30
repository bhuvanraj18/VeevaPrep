Feature: Website Functionality

  Background:
    Given I launch the browser
    When I open the website with URL

    Scenario: Open website
    Then Website should open successfully
    Scenario: Verify the website URL
            Then The website title should be Google
    Scenario: Verify the website
            Then The Website URL should contain google
    Scenario: Refresh the website
            And User refresh the page
            Then The website should be displayed
    Scenario: Navigate back and forward
            And User navigate Back
            Then The website should be displayed

