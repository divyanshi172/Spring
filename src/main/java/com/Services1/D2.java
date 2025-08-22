package com.Services1;

import org.springframework.stereotype.Component;

@Component
public class D2 implements Yashi {
	public D2() {
		super();
		System.out.println("this is d2");
	}

	@Override
	public String myname(String x) {
		System.out.println("d2");
		return x;
	}
}
