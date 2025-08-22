package com.Services1;

import org.springframework.stereotype.Component;

@Component
public class D1 implements Yashi {
	public D1() {
		super();
		System.out.println("this is d1");
	}

	@Override
public String myname(String x) {
		System.out.println("d1");
	return x;
}
}
