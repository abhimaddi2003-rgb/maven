package com.vtiger.Listeners;

import org.testng.IRetryAnalyzer;
import org.testng.ITestResult;

public class RetryAnalyzerImplementation implements IRetryAnalyzer {
	int count =0;
	int fCount =3;

	@Override
	public boolean retry(ITestResult result) {
	
	while(count<fCount) {
		count++;
		return true;
	}
		return false;
	}
	
	

}
