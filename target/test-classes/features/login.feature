#gherkin lang..

Feature: fb Login

Scenario: Fb Login

Given user is on fb login page
When user enters valid username and password
Then use should be able to login


#Scenario: Fb create user
#Given the user is on fb create user page
#When he enters user first name
#And he enters user last name
#Then check username is present in textbox
#But User mobile field should be blank