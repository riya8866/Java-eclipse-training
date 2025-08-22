package com.shiksha.basic;

import org.springframework.context.support.FileSystemXmlApplicationContext;
import com.shiksha.basic.beans.RestBean;

// import javax.swing.plaf.synth.SynthOptionPaneUI;

import org.springframework.context.ApplicationContext;
public class RestApp {
   public static void main(String[] args) {
	ApplicationContext ac=new FileSystemXmlApplicationContext("C:\\Users\\manis\\OneDrive\\Desktop\\NotepadJava\\SpringDemo5\\resources\\RestCfg.xml");
    
    RestBean rb=ac.getBean(RestBean.class);
    rb.m1();
    System.out.println(rb);
   
   }
}
