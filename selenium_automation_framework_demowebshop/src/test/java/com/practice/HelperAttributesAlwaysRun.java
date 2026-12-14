package com.practice;

import org.testng.annotations.Test;

public class HelperAttributesAlwaysRun {
	@Test
	void testMethodA() {
		System.out.println("testMethodA"); //need to make a syntactical mistake in this method while running the program
	}
	@Test(dependsOnMethods = "testMethodA", alwaysRun = true)
	void testMethodB() {
		System.out.println("testMethodB");
	}
	@Test(dependsOnMethods = "testMethodA", alwaysRun = true)
	void testMethodC() {
		System.out.println("testMethodC");
	}

}
