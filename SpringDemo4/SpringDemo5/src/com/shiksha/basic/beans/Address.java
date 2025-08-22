package com.shiksha.basic.beans;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
 

@Component
public class Address {
	
	  @Value ("109")
      private int houseNo;
	  @Value ("E")
      private String houseBlock;
	  @Value ("992828")
      private int pinCode;
	
      
    @Override
	public String toString() {
		return "Address [houseNo=" + houseNo + ", houseBlock=" + houseBlock + ", pinCode=" + pinCode + "]";
	}
}
