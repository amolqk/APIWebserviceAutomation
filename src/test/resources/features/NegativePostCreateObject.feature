#Feature: Error And Edge scenarios
#
#  Scenario Outline: Verify an item can be created
#    Given user sends invalid object "<fileName>"
#    Then a 400 response code is returned
#    Examples:
#      | fileName                           |
#      | createObjectmissingName.json       |
#      | createObjectWrongYearType.json     |
#      | createObjectMissingData.json       |
#      | createObjectUnsupportedFields.json |
#      | createObjectWrongPriceType.json    |
#      | yearlesssThanZero.json             |


