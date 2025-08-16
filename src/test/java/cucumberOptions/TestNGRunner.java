package cucumberOptions;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(features="src/test/java/features"
,glue = "stepDefinitions"
,plugin= {"pretty", "html:target/Cucumber.html"})

public class TestNGRunner extends AbstractTestNGCucumberTests{

}
