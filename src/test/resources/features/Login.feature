Feature: Login Functionality

Scenario Outline: Login with valid credentials
Given User has navigated to login page
When User has enters valid email address <username> into email field
And User has enters valid password <password> into password field
And User clicks on Login button
Then User should get Successfully logged in
Examples:
|username                     |password   |
|ramsai14264@gmail.com        |Tutsninja@1|
|pavanareti@gmail.com         |Tutsninja@1|
|vinayareti@gmail.com         |Tutsninja@1|


Scenario: Login with invalid credentials
Given User has navigated to login page
When User enters invalid email address into email field
And User enters inavlid password "nmansma" into password field
And User clicks on Login button
Then User should get proper warning message about credentials mismatch

Scenario: Login with valid email and invalid password
Given User has navigated to login page
When User has enters valid email address "ramsai14264@gmail.com" into email field
And User enters inavlid password "nmansma" into password field
And User clicks on Login button
Then User should get proper warning message about credentials mismatch

Scenario: Login with invalild email and valid password
Given User has navigated to login page
When User enters invalid email address into email field
And User has enters valid password "Tutsninja@1" into password field
And User clicks on Login button
Then User should get proper warning message about credentials mismatch

Scenario: Login without giving any credentials
Given User has navigated to login page
When User dont enter email address into email field
And User dont enter password into password field
And User clicks on Login button
Then User should get proper warning message about credentials mismatch

#ramsai14264@gmail.com	Tutsninja@1
#pavanareti@gmail.com	Tutsninja@1
#vinayareti@gmail.com	Tutsninja@1

