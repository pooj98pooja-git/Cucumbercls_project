
package com.flipkart.stepdefenition;

import org.junit.runner.RunWith;
import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

@RunWith(Cucumber.class)
@CucumberOptions(
	    features = "src/test/resources/Features/insurance.feature",
	    glue = {"com.flipkart.stepdefenition"},
	    plugin = {"pretty", "html:target/sample.html"},
	    monochrome = true,
	    dryRun = false
//	    	    tags = "@sanity"
	)

    
    //@sanity and @smoke → Both tags must match.@sanity or @smoke → Either tag can match.not @smoke → Excludes smoke scenarios.

public class TestRunner {
}
