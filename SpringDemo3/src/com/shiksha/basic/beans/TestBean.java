package com.shiksha.basic.beans;

public class TestBean {
   public int getEmpNo() {
		return empNo;
	}
	public void setEmpNo(int empNo) {
		this.empNo = empNo;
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
	public String toString() {
		return "empNo : " + empNo + "\nempName : " + empName +"\nempSal :  " + empSal; 
	}
   private int empNo;
   private String empName;
   private Double empSal;
   
   
}
