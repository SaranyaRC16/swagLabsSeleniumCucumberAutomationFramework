Feature: Login Page functionality

Scenario: Check for login page url
Given when user is on the login page
When user checks for the login page url
Then login page url should be displayed correctly

Scenario: Check for login page title
Given when user is on the login page
When user checks for the login page title
Then login page title should be displayed correctly

Scenario Outline: Check for invalid login
Given when user is on the login page
When user performs login with incorrect "<username>" or incorrect "<password>"
Then "<expectedError>" should be displayed
Examples:
|username|password|expectedError|
|locked_out_user|secret_sauce|Epic sadface: Sorry, this user has been locked out.|
|standard_user|password10|Epic sadface: Username and password do not match any user in this service|
|Admin|secret_sauce|Epic sadface: Username and password do not match any user in this service|