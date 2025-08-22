package com.shiksha.basic;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;
import com.shiksha.basic.beans.TestBean;

public class TestApp{ 

public static void main(String args[]) {
   ApplicationContext ac=new ClassPathXmlApplicationContext("TestCfg.xml");
   TestBean tb=ac.getBean(TestBean.class);
   
   System.out.println(tb);
}
}// if we use constructor injection we have to use it completely .
// if we are using setter , it is partially injection. 
