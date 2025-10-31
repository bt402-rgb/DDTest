package runner;

import org.junit.runner.RunWith;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

@RunWith(Cucumber.class)
@CucumberOptions(
		monochrome = true,
		dryRun = false,
		features = "src/test/java/features",
		glue ="stepsTest",
		plugin= {"pretty",
				"html:target/htmlreport.html",
				"json:target/htmlreport.json"
		}
		)
public class TestRunnerTest {

}
