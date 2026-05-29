Feature: validating place apis

@addPlace @regression
Scenario Outline: verify if place is being added using ADDPlaceApi
Given add place payload with "<name>" "<language>" "<address>"
When user calls "addPlaceAPI" with "POST" http request                           
Then the API call got success with status code 200
And "status" in response body is "OK" 
And "scope" in response body is "APP"
And verify place_id created maps to "<name>" using "getPlaceAPI"

# addPlaceAPI name same hona chahiye APIResource ke method addPlaceAPI method name ke  # used for comment here in feature file /*....*/ for multiline comments

Examples:
|name   |  language|  address         |
|aahouse|english   |world cross center|
#|bbhouse|eng       |world center      |

@deletePlace @regression
Scenario: verify if delete functinality is working

Given deleteplace payload 
When user calls "deletePlaceAPI" with "POST" http request                           
Then the API call got success with status code 200
And "status" in response body is "OK" 