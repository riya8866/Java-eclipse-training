package com.shiksha.basic;

import org.springframework.context.ApplicationContext;

import org.springframework.context.support.ClassPathXmlApplicationContext;

import com.shiksha.basic.demo.DemoBean;

public class DemoApp {
   public static void main(String args[]) {
	   ApplicationContext ac = new ClassPathXmlApplicationContext("DemoCfg.xml");
	   DemoBean dg=ac.getBean(DemoBean.class);
	   dg.m2();
   }
}
