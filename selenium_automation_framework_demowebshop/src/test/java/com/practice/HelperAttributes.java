package com.practice;

import org.testng.annotations.Test;

public class HelperAttributes {
	@Test(priority = -1)
	void patientRegistration() {
		System.out.println("patientRegistration");
	}
	@Test(priority = 0, dependsOnMethods = "patientRegistration")
	void patientDiagnosys() {
		System.out.println("patientDiagnosys");
	}
	@Test(priority = 1, enabled = false, dependsOnMethods = "patientRegistration")
	void patientBloodTest() {
		System.out.println("patientBloodTest");
	}
	@Test(priority = 2, dependsOnMethods = "patientRegistration")
	void patientPrescription() {
		System.out.println("patientPrescription");
	}

}
