package com.main1;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import com.Services1.Betu;

import jdk.internal.org.jline.terminal.TerminalBuilder.SystemOutput;
public class Controller {
public static void main(String[]args) {
	ApplicationContext container= new ClassPathXmlApplicationContext("Application.xml");
	
	Betu z =container.getBean(Betu.class);
	System.out.println(z.nothing());
}
}
