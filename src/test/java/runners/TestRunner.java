package runners;

import org.junit.runner.RunWith;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

@RunWith(Cucumber.class)
@CucumberOptions(
        features = "src/test/resources/features",
        glue = {"stepDefinitions"}, 
//        tags = "@Regression",
        monochrome = true,
        plugin = {
                "pretty",
                "json:target/reportFiles/cucumber-report.json",
                "html:target/reportFiles/cucumber-report.html"
        }
)

public class TestRunner {

}

//To run through command prompt:-
//To complete project:- 	mvn test
//To run particular tag:-	mvn test -Dcucumber.options="--tags @AddPlace" 
//To generate reports:-		mvn test verify 

