package runners;

import hooks.Hooks;
import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;
import org.junit.After;
import org.junit.Before;
import org.junit.runner.RunWith;

@RunWith(Cucumber.class)
@CucumberOptions(
        features ="C:\\Users\\bhuva\\IdeaProjects\\VeevaPrep\\Cucumber\\Cucumber-Day1\\src\\test\\resources\\feature\\login.feature",
        glue ={"stepDefinitions"},
        plugin ={"pretty"},
        monochrome =true,
        dryRun = true
        )
public class TestRunner {

}
