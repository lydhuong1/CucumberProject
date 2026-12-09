package runners;

import io.cucumber.core.backend.CucumberBackendException;
import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;
import org.junit.runner.RunWith;


@RunWith(Cucumber.class)
  @CucumberOptions(
          features="src/test/resources/features",
          glue="stepdefinitions",
          tags="@add",
          dryRun = false

   )

    public class TestRunner {
}
