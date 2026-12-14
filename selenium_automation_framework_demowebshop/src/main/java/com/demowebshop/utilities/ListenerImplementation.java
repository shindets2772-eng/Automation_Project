package com.demowebshop.utilities;

import java.io.IOException;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;
import org.testng.Reporter;

public class ListenerImplementation implements ITestListener {

	@Override
	public void onTestStart(ITestResult result) {
		Reporter.log(result.getName()+ " Test Started", true);
	}
	@Override
	public void onTestSuccess(ITestResult result) {
		Reporter.log(result.getName()+ " Test Passed", true);
	}
	@Override
	public void onTestFailure(ITestResult result) {
		Reporter.log(result.getName()+ " Test Failed", true);
		try {
			ScreenshotUtility.takeScreenShotOfWebPage(result.getName());
		} catch (IOException e) {
				e.printStackTrace();
		}
	}
	@Override
	public void onTestSkipped(ITestResult result) {
		Reporter.log(result.getName()+ " Test Skipped", true);
	}
	@Override
	public void onStart(ITestContext context) {
		Reporter.log(context.getName()+ " Test Execution Started", true);
	}
	@Override
	public void onFinish(ITestContext context) {
		Reporter.log(context.getName()+ " Test Execution Finished", true);
	}

}