Feature: Login feature

Scenario: Verify login is successfull with valid login credentials
Given Login page is displayed
When User enters valid username and password
When User clicks on login button
Then Product page is displayed 