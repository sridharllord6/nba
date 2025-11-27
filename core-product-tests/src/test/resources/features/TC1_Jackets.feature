Feature: Men's Jackets on Warriors Shop
  
  Scenario: Extract all Men's Jackets information
    Given I navigate to Warriors home page
    When I go to Shop menu and select Men's
    And I find all Jackets from paginated pages
    Then I should store Jacket details to text file
    And Attach the file to report
    