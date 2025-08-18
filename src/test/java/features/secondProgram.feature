# This is a test file created for hooks demo

Feature: Application login

Background:
Given User is on signup page
Then Login is succssfull
And Home page is displayed

@UserLogin
Scenario: User page default signup
When User signup into application
|Rahul|
|Test|
|rahul@test.com|
|123|

@DebitUserLogin @DebitCardUserLogin 
Scenario: User page default signup
Given User is on signup page
When User signup into application
|Debit|
|Test|
|debit@test.com|
|456|

@CreditUserLogin 
Scenario: User page default signup
Given User is on signup page
When User signup into application
|Credit|
|Test|
|credit@test.com|
|789|

@NetBankingLogin
Scenario: User page default signup
Given User is on signup page
When User signup into application
|NetBanking|
|Test|
|netbanking@test.com|
|000|

# This is added to test the dry run logic. Uncomment to see
# And Here the step will fail