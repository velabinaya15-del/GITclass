package org.SauceDemo;

import java.lang.reflect.Constructor;
import java.lang.reflect.Method;

import org.testng.IAnnotationTransformer;
import org.testng.IRetryAnalyzer;
import org.testng.annotations.ITestAnnotation;

public class ListenerClass implements IAnnotationTransformer{

	@Override
	public void transform(ITestAnnotation a, Class testClass, Constructor testConstructor, Method testMethod) {
		 
   	 IRetryAnalyzer retry = a.getRetryAnalyzer(); 
        if (retry == null) {
            a.setRetryAnalyzer(Retryfailed.class); 
        }
    }
}


		  

		      
