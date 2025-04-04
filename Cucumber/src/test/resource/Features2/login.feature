Feature: Login feature
@set2
Scenario: Verify login is successfull with valid login credentials
Given The Login is displayed
When User enters valid "<username>" and "<password>"
Then User session should be available

Examples:
| username      | password |
| standard_user | secret_sauce |