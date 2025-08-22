package com.shiksha.basic.beans;

public class AppBean {
    private String empName;
    public String getEmpName() {
		return empName;
	}
	public void setEmpName(String empName) {
		this.empName = empName;
	}
	public Address getEmpAddress() {
		return empAddress;
	}
	public void setEmpAddress(Address empAddress) {
		this.empAddress = empAddress;
	}
	private Address empAddress;
	public String toString() {
		return "empName : " + empName + "\nempAddress: " + empAddress;
	}
    
}
