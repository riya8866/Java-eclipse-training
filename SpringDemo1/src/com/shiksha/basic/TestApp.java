package com.shiksha.basic;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;
import org.springframework.context.support.FileSystemXmlApplicationContext;
import com.shiksha.basic.beans.TestBean;
  public class TestApp {
  public static void main(String[] args) {
	ApplicationContext ac= new FileSystemXmlApplicationContext("C:\\Users\\manis\\OneDrive\\Desktop\\NotepadJava\\SpringDemo1\\src\\TestCfg.xml");
	TestBean tb=ac.getBean(TestBean.class);
	System.out.println(tb.toString()); 
}
  }