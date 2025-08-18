package cucumber;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

/*
	 @CucumberOptions is used to create a test runner
	 AbstractTestNGCucumberTests - allows us to run tests
 */

@CucumberOptions(features = "src/test/java/features", 
				 glue = "stepDefinitions", 
				 monochrome = true,
				 tags = "not @Ignore",
				 plugin = {"pretty", "html:target/cucumber.html","json:target/cucumber.json"}
			 //, dryRun = true
)
public class TestNGRunner extends AbstractTestNGCucumberTests{


}

/*
 * features = "src/test/java/features" -  is the path or the feature files that needs to be run
 * glue = "stepDefinitions" - is the package where the step definition file is present, no need of full path
 * monochrome = true - to see output in plain English. By default it is 64 encoded format
 */


/* 
 * Tags in Cucumber
 * tags = "not @Ignore" will run everything that is not marked with @Ignore
 * tags = "@SmokeTest" will everything that is marked with @SmokeTest
 * tags = "@RegressionTest and @SmokeTest"
 * tags = "@RegressionTest or @SmokeTest" 
 * We can also mention combination of tags. And will check both conditions, or will check any of the condition, 
 * so if any feature is marked with individual annotation. It will still run
 * These tags are custom and not predefined. We can give any tag like @Exclude or @DontRun and it will still work
 */

/* 
 * Reporting in cucumber
 * plugin = {"pretty", "html:target/cucumber.html"} - to generate report in html format
 * plugin = {"pretty", "json:target/cucumber.json"} - to generate report in json format
 * This property is used to generate reports of our tests.
 * Reports are available under path target in project. Open it in a web browser and see
 */

/*
 * dryRun = true
 * its used to make sure that step definitions are present for feature files
 */