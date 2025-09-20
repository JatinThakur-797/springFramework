package com.beanlifecycle;

import javax.annotation.PostConstruct;
import javax.annotation.PreDestroy;

public class LifecycleUsingAnotations {

	@PostConstruct
	public void init() {
		System.out.println("Inside the init method");
	}

	@PreDestroy
	public void destroy() {
		System.out.println("Inside the destroy method");
	}
}
