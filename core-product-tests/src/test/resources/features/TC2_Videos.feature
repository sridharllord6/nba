Feature: Video Feeds Analysis
  
  Scenario: Count video feeds by age
    Given I navigate to Warriors home page
    When I hover on menu item and click New & Features
    Then I count total number of video feeds
    And I count videos present for 3 days or more