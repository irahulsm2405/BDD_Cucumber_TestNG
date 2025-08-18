package stepDefinitions;

import java.util.List;

import org.testng.Assert;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

/*
 * Steps can be reused by just mentioning the same name for multiple scenarios,
 * While writing a new scenario, analyze and check if any of the previous step can be reused rather than creating new step 
 */

public class MainSteps {
	
	// Normal use case steps
	
	@Given("User is on Netbanking landing page")
	public void landingPage() {
		System.out.println("User is on Net banking login page");
	}
	
	//Follow this when we want to take input from feature file. We can write as many credentials as long as line is same
	@When("User login into application with {string} and password {string}")
	public void user_login_into_application_with_and_password(String username, String password) {
	    System.out.println(username+" login successful");
	}

	@When("User login into application")
	public void user_login_into_application() {
		System.out.println("User logged into the application");
	}

	@Then("Home page is displayed")
	public void home_page_is_displayed() {
		System.out.println("User landed on the home page");
	}

	@Then("cards are displayed")
	public void cards_are_displayed() {
		System.out.println("Credit cards are displayed");
	}
	
	// Step definition for combination of string
	@When("User login into application with {string} and password {string} combination of String")
	public void stringCombinationLogin(String username, String password) {
	    System.out.println("User "+username+" logged in with password: "+password);
	}

	// Step definition for combination any data type. (.+) is the regular expression that makes input generic. ^...$ tells that it has a regex.
	@When("^User login into application with (.+) and (.+) combination$")
	public void anyDataCombination(String username, int password) {
	    System.out.println("User "+ username + " with password: " + password);
	}
	
	// Multiple inputs at once using data table
	@Given("User is on signup page")
	public void user_is_on_signup_page() {
		System.out.println("Landed on signup page");
	}
	@When("User signup into application")
	public void user_signup_into_application(List<String> data) {
		System.out.println("First Name: " + data.get(0));
		System.out.println("Last Name: " + data.get(1));
		System.out.println("Email: " + data.get(2));
		System.out.println("Phone: " + data.get(3));
	}
	@Then("Login is succssfull")
	public void login_is_succssfull() {
	    System.out.println("Login successful");
	    
	    // This has been added for checking failed reports. Uncomment to see how a failed report looks like
	    //Assert.assertTrue(false);
	}
}
