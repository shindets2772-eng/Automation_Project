package com.practice;

import org.testng.annotations.Test;

public class HelperAttributesInvocationCount {
	@Test(invocationCount = 5)
	void testMethod() {
		System.out.println("Executing test method");
	}
	@Test(timeOut = 3000)
	void testMethod1() throws InterruptedException {
		System.out.println("Executing test method1");
		Thread.sleep(4000);
	}

}
