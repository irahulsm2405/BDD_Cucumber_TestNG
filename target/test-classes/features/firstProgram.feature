Feature: Application Login

# In below scenarios we could see that Given, When and And condition is same for all.
# So instead writing them again in each scenario we can consolidate it under background (Similar to @BeforeEach in JUnit)

Background:
Given User is on Netbanking landing page
Then Home page is displayed
And cards are displayed

#Normal way

Scenario: Admin Page  login
When User login into application

#Reuablility with passing values

Scenario: Admin Page login
When User login into application with "admin" and password "12345"


@Ignore
Scenario: User Page login
When User login into application with "user" and password "54321"


# What if want to run this test for multiple users, we cannot copy paste it multiple times.
# Instead we can use Scenario outline. It is used to run a test multiple times. Check below
# Scenario outline is used to make the test parameterized for multiple inputs

@RegressionTest
Scenario Outline: Page login
When User login into application with "<username>" and password "<password>" combination of String

Examples:
| username | password |
|  admin   | admin@123 |
|   user   | user@456 |
|  debit   | debitUser@789 |

# When we want to pass any data type we can do like this
@RegressionTest @SmokeTest
Scenario Outline: Page login
When User login into application with "<username>" and <password> combination

Examples:
| username | password |
|  admin   | 123 |
|   user   | 456 |
|  debit   | 789 |


# What if we are filling out a big form that has 10-15 data inputs. We will have to write a big line with all data members.
# We can avoid writing big lines and do below

@SmokeTest
Scenario: User page default signup
Given User is on signup page
When User signup into application
|Rahul|
|Test|
|rahul@test.com|
|1234567890|
Then Login is succssfull
And Home page is displayed

