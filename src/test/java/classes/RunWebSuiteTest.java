package classes;

import org.junit.runner.RunWith;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;
import io.cucumber.junit.CucumberOptions.SnippetType;

@RunWith(Cucumber.class)
@CucumberOptions(
		features = {"src\\spec\\features\\feature_files"},
		plugin = {"pretty","html:target/cucmber-report.html"} ,
		tags = ("@Apropos"),
		//glue = {"src.test.java.step_definitions",
		 //         "src.test.java.utils"},
		monochrome = true,
		snippets = SnippetType.CAMELCASE
		)

public class RunWebSuiteTest {

	

	

}
