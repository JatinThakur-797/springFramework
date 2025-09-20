package com.beanlifecycle;

import org.springframework.context.support.AbstractApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Main {
	public static void main(String[] args) {

		// Life cycle method using xml file
//		AbstractApplicationContext context = new ClassPathXmlApplicationContext(
//				"com/beanlifecycle/lifecycleconfig.xml");
//		LifeCycleUsingXML l = context.getBean("xmlLife", LifeCycleUsingXML.class);
//		context.registerShutdownHook();

		// Life cylce method using interface
//		AbstractApplicationContext context = new ClassPathXmlApplicationContext(
//				"com/beanlifecycle/lifecycleconfig.xml");
//		LifeCycleUsingInterface life = context.getBean("interfaceLife", LifeCycleUsingInterface.class);
//		context.registerShutdownHook();

		// Life cycle method using anotation

		AbstractApplicationContext context = new ClassPathXmlApplicationContext(
				"com/beanlifecycle/lifecycleconfig.xml");
		LifecycleUsingAnotations anotations = context.getBean("anotationsLife", LifecycleUsingAnotations.class);
		context.registerShutdownHook();
	}
}
