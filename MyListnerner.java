package com.Listnermethod;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;



public class MyListnerner implements ITestListener {

	@Override
	public void onTestStart(ITestResult result) {
		System.out.println("Test Case Execution Started"+result.getName());
	}

	@Override
	public void onTestSuccess(ITestResult result) {
		System.out.println("Test Case Execution Pass"+result.getName());
	}

	@Override
	public void onTestFailure(ITestResult result) {
		System.out.println("Test Case Execution Fail"+result.getName());
	}

	@Override
	public void onTestSkipped(ITestResult result) {
		System.out.println("Test Case Execution Skipped"+result.getName());
	}

	@Override
	public void onFinish(ITestContext context) {
		System.out.println("Test Case Execution Ended");
	}


}
