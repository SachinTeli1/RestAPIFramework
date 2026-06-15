Feature: Validating Place APIs

  @AddPlace @Regression
  Scenario Outline: Verify if place is being successfully added using AddPlaceAPI
    Given AddPlace Payload with "<Name>", "<Address>", "<Language>"
    When User calls "AddPlaceAPI" with "POST" http request
    Then The API call got success with status code 200
    And "status" in response body is "OK"
    And "scope" in response body is "APP"
    And verify place_Id created maps to "<Name>" using "GetPlaceAPI"

    Examples: 
      | Name        | Address             | Language |
      | Office      | MG Road, Trinity    | English  |
 #     | White House | Whitefield Kadugodi | Kannada  |

  @DeletePlace @Regression
  Scenario: Verify that Delete Place functionality is working
    Given DeletePlace Payload
    When User calls "DeletePlaceAPI" with "POST" http request
    Then The API call got success with status code 200
    And "status" in response body is "OK"
