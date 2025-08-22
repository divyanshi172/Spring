package com.Services1;

import org.springframework.stereotype.Component;

@Component
public class D3 implements Yashi {
	public D3() {
		super();
		System.out.println("this is d3");
	}

	@Override
	public String myname(String x) {
		System.out.println("d3");
		return x;
	}
}
