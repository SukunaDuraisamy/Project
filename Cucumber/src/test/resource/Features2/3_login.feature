Feature: Login feature


Scenario Outline: Login the website with valid details

	When User click on login
	When Enter the "<email>" and "<password>"
	When User click the login button
	Then The application should display the webpage
	
Examples:

|email            |password|
|vigneshsuku@gmail.com|123456|
|suku@gmail.com   |123456|