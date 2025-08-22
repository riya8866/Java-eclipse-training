package com.shiksha.basic.beans;
import org.springframework.stereotype.Component;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Scope;
@Component
@Scope(scopeName="prototype")
public class RestBean {
	
	@Value("20")
   private int age;	
	@Value ("Amit")
	private String empName;
	@Value("1000.99")
	private Double empSal;
	
	@Autowired
	private Address empAddress;
	
   public void m1() {
	   System.out.println("hi guys.......");
   }

@Override
public String toString() {
	return "RestBean [age=" + age + ", empName=" + empName + ", empSal=" + empSal + ", empAddress=" + empAddress + "]";
}

}
