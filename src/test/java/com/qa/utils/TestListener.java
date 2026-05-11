package com.qa.utils;

import org.apache.log4j.Logger;
import org.testng.ITestListener;
import org.testng.ITestResult;

public class TestListener implements ITestListener{
	
private static final Logger log = Logger.getLogger(TestListener.class);
	
	
	public void onTestStart(ITestResult result) {
		log.info("test started:"+result.getName());
	}

    
    public void onTestSuccess(ITestResult result) {
        String msg = (String) result.getAttribute("customMessage");
        log.info("Test Passed: " + result.getName() + 
                 " | Message: " + msg);
    }

    
    public void onTestFailure(ITestResult result) {
        String msg = (String) result.getAttribute("customMessage");
        log.error("Test Failed: " + result.getName() + 
                  " | Message: " + msg, result.getThrowable());
    }

}
