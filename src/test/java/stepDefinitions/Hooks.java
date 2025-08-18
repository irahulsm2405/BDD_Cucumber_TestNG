package stepDefinitions;

import io.cucumber.java.After;
import io.cucumber.java.AfterStep;
import io.cucumber.java.Before;
import io.cucumber.java.BeforeStep;

/*
 * Background key word is specific only to a feature file. If we want some setup logic then we need to write it again in every feature file
 * In such cases we use hooks. Hooks will run as per configuration and is not dependent on feature file.
 */

public class Hooks {

	@Before
	public void init() {
		System.out.println(" ");
		System.out.println("I am @Before and I run before each scenario");
	}
	
	@After
	public void cleanup() {
		System.out.println("I am @After and I run after each scenario");
		System.out.println(" ");
	}
	
    @BeforeStep
    public void beforeStep() {
    	System.out.println(" ");
        System.out.println("I am @BeforeStep and I run before each step");
    }

    @AfterStep
    public void afterStep() {
        System.out.println("I am @AterStep and I run after each step");
        System.out.println(" ");
    }
    
	@Before("@UserLogin")
	public void userInit() {
		System.out.println(" ");
		System.out.println("I am @Before with parameter and I run only before scenario marked @UserLogin");
	}
	
	@After("@UserLogin")
	public void userCleanup() {
		System.out.println("I am @After with parameter and I run only after scenario marked @UserLogin");
		System.out.println(" ");
	}
	
	@Before("@DebitUserLogin and @DebitCardUserLogin")
	public void userAndDebitInit() {
		System.out.println(" ");
		System.out.println("I am @Before with parameter and I run only before scenario marked with @DebitUserLogin and @DebitCardUserLogin");
	}
	
	@After("@CreditUserLogin or @NetBankingLogin")
	public void userAndDebitCleanup() {
		System.out.println("I am @After with parameter and I run only after scenario marked with @CreditUserLogin or @NetBankingLogin");
		System.out.println(" ");
	}
	
	// For before with order, the lowest number will run first. e.g 1 -> 2 -> 3
	@Before(order = 1)
	public void before1() {
	    System.out.println("I am before hook with order 1");
	}

	@Before(order = 2)
	public void before2() {
	    System.out.println("I am before hook with order 2");
	}
	
	// For after with order, the lowest number will run last. e.g 3 -> 2 -> 1
	@After(order = 2)
	public void after2() {
	    System.out.println("I am after hook with order 2");
	}
	@After(order = 1)
	public void after1() {
	    System.out.println("I am after hook with order 1");
	    System.out.println(" ");
	}
    
}
