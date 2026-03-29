
Feature: Happy path scenarios

  @ProductSetup
  Scenario Outline: Verify an item can be created
    When User create an Object
      | name     | <name>            |
      | price    | <price>           |
      | fileName | createObject.json |
      | year     | <year>            |
      | cpu      | <cpu>             |
      | disk     | <disk>            |
    Then a 200 response code is returned
    And verify new object created
      | name                  | <name>  |
      | data.price            | <price> |
      | data.year             | <year>  |
      | data.'CPU model'      | <cpu>   |
      | data.'Hard disk size' | <disk>  |
    Examples:
      | name                 | price   | year | cpu           | disk |
      | Apple MacBook Pro 16 | 1849.99 | 1986 | Intel Core i9 | 1 TB |

    Scenario: verify get all objects
      When User execute GetObjects API
      Then a 200 response code is returned
      And response matches the schema "objects.json"
      And verify response body


  Scenario: verify get object By Id
    When User execute GetObject by Id
    Then a 200 response code is returned
    And response matches the schema "object7.json"

  Scenario: verify get object with invalid objectId
    When User execute GetObject by Id "xyz"
    Then a 404 response code is returned

  @ClearProduct
  Scenario: verify delete object
    When User execute delete Object
    Then a 200 response code is returned
    When User execute GetObject for deleted item
    Then a 404 response code is returned


