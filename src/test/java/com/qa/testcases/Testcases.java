package com.qa.testcases;

import org.testng.Assert;
import org.testng.Reporter;
import org.testng.annotations.Test;

public class Testcases {
	
	@Test
    public void verifyGoogleTitle() {
        Reporter.getCurrentTestResult().setAttribute("customMessage", 
            "Verifying Google homepage title");

        String actualTitle = "Google";
        Assert.assertEquals(actualTitle, "Google"); // Pass
    }

    @Test
    public void failingTest() {
        Reporter.getCurrentTestResult().setAttribute("customMessage", 
            "Checking Bing homepage title");

        String actualTitle = "Google";
        Assert.assertEquals(actualTitle, "Bing"); // Fail
    }

}
