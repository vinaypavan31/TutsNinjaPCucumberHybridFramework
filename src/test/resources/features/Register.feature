Feature: Registration functionality

Scenario: User creates an account only with mandatory fields
Given User navigates to register account page
When User enters the below details
|firstName	|Venkat					|
|lastName	|Matta					|
|telephone	|1233333333				|
|password	|123456					|
And User select Privacy Policy
And User clicks on Continue button
Then User account should get created sussessfully


Scenario: User creates an account only with all fields
Given User navigates to register account page
When User enters the below details
|firstName	|Venkat					|
|lastName	|Matta					|
|telephone	|1233333333				|
|password	|123456					|
And User selects Yes for NewsLetter
And User select Privacy Policy
And User clicks on Continue button
Then User account should get created sussessfully

Scenario: User creates a duplicate account
Given User navigates to register account page
When User enters the below details into below fields with duplicate email
|firstName	|Venkat					|
|lastName	|Matta					|
|email		|venkatmatta1@gmail.com	|
|telephone	|1233333333				|
|password	|123456					|
And User selects Yes for NewsLetter
And User select Privacy Policy
And User clicks on Continue button
Then User should get a proper warning about duplicate email

Scenario: User creates an account without filling any details
Given User navigates to register account page
When User dont enter any details into fields
And User clicks on Continue button
Then User should get a proper warning messages for every mandatory field


