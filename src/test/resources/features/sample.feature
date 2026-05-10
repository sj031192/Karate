Feature: Sample Karate API Automation

  Scenario: Validate a GET request to a public API
    Given url baseUrl + '/todos/1'
    When method get
    Then status 200
    And match response.id == 1  