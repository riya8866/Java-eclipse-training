package com.shiksha.basic.beans;
// Spring Bean Class . 
public class TestBean {
    public int getAge() {
		return age;
	}
	public void setAge(int age) {
		this.age = age;
	}
	public String getEmpName() {
		return empName;
	}
	public void setEmpName(String empName) {
		this.empName = empName;
	}
	public Double getEmpSal() {
		return empSal;
	}
	public void setEmpSal(Double empSal) {
		this.empSal = empSal;
	}
	private int age;
    private String empName;
    private Double empSal;
	@Override
	public String toString() {
		return "TestBean [age=" + age + ", empName=" + empName + ", empSal=" + empSal + "]";
	}
    
        
}
// SingleTon Bean Class create one object . . 
// singleton have different object of same refrence . 
////in prototype when request from getbean it give prototype and provide fresh object. 
// default scope is sinlgeton . 
//spring class dependency --- primitive , wrapper object , string , array , collection , user defined , pre defined object. 
// if springbean dependent on other object , it will check  , spring container will provide that project ...
//setter injection , constructor injection...