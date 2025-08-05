package com.cjc.model;

public class Address 
{
	private int pincode;
	private String areaname;
	private String cityname;

	public Address(int pincode, String areaname, String cityname)
	{
		this.areaname=areaname;
		this.pincode=pincode;
		this.cityname=cityname;
	}

	public int getPincode() {
		return pincode;
	}

	public String getAreaname() {
		return areaname;
	}

	public String getCityname() {
		return cityname;
	}
	

}
