package com.shiksha.basic.beans;

public class Address {
     public int getHouseNo() {
		return houseNo;
	}
	public void setHouseNo(int houseNo) {
		this.houseNo = houseNo;
	}
	public String getHouseBlock() {
		return houseBlock;
	}
	public void setHouseBlock(String houseBlock) {
		this.houseBlock = houseBlock;
	}
	public int getPinCode() {
		return pinCode;
	}
	public void setPinCode(int pinCode) {
		this.pinCode = pinCode;
	}
	 private int houseNo;
     private String houseBlock;
     private int pinCode;
     public String toString() {
    	 return "houseNo : " + houseNo + "\nhouseBlock : " + houseBlock  +"\npinCode" + pinCode;
     }
     
}
