package com.thinkConstructive.Model;

public class cloudVendor {

	private String vendorId;
	private String vendorName;
	private String vendorPhoneNumber;
	private String vendorAddress;
	
	
	public String getVendorId() {
		return vendorId;
	}
	public void setVendorId(String vendorId) {
		this.vendorId = vendorId;
	}
	public String getVendorName() {
		return vendorName;
	}
	public void setVendorName(String vendorName) {
		this.vendorName = vendorName;
	}
	public String getVendorPhoneNumber() {
		return vendorPhoneNumber;
	}
	public void setVendorPhoneNumber(String vendorPhoneNumber) {
		this.vendorPhoneNumber = vendorPhoneNumber;
	}
	public String getVendorAddress() {
		return vendorAddress;
	}
	public void setVendorAddress(String vendorAddress) {
		this.vendorAddress = vendorAddress;
	}
	
	
	
	public cloudVendor(String vendorId, String vendorName, String vendorPhoneNumber, String vendorAddress) {
		super();
		this.vendorId = vendorId;
		this.vendorName = vendorName;
		this.vendorPhoneNumber = vendorPhoneNumber;
		this.vendorAddress = vendorAddress;
	}
	
	public cloudVendor() {
	//no arg construcotr
	}
	
	
}
