Feature: Login feature
@set3
Scenario: Verify login is successfull with valid login credentials
Given Login page is displayed
When User enters valid "<username>" and "<password>"
When User clicks on login button
Then Product page is displayed 

Examples:
|username			|password			|
|standard_user| secret_sauce|
#|standard_user| secret_sauce1|