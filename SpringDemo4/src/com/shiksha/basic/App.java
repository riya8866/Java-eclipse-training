package com.shiksha.basic;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;
import org.springframework.context.support.FileSystemXmlApplicationContext;

import com.shiksha.basic.beans.AppBean;

public class App {
    public static void main(String args[]) {
    	ApplicationContext ac=new FileSystemXmlApplicationContext("C:\\Users\\manis\\OneDrive\\Desktop\\NotepadJava\\SpringDemo4\\resources\\AppCfg.xml");
    	
    	
    AppBean ab=ac.getBean(AppBean.class);
    System.out.println(ab);
    }
}
