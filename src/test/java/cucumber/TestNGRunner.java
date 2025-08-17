package cucumber;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

/*
	 @CucumberOptions is used to create a test runner
	 AbstractTestNGCucumberTests - allows us to run tests
 */

@CucumberOptions(features = "src/test/java/features", glue = "stepDefinitions", monochrome = true,tags = "not @Ignore")
public class TestNGRunner extends AbstractTestNGCucumberTests{


}

/*
 * features = "src/test/java/features" -  is the path or the feature files that needs to be run
 * glue = "stepDefinitions" - is the package where the step definition file is present, no need of full path
 * monochrome = true - to see output in plain English. By default it is 64 encoded format
 */


/* Tags in Cucumber
 * tags = "not @Ignore" will run everything that is not marked with @Ignore
 * tags = "@SmokeTest" will everything that is marked with @SmokeTest
 * tags = "@RegressionTest and @SmokeTest"
 * tags = "@RegressionTest or @SmokeTest" 
 * We can also mention combination of tags. And will check both conditions, or will check any of the condition, 
 * so if any feature is marked with individual annotation. It will still run
 * These tags are custom and not predefined. We can give any tag like @Exclude or @DontRun and it will still work
 */
