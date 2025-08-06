package com.demo.request;

public class AddvaceReq {

	private String name;
	private String emailId;
	private String mobileNo;
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getEmailId() {
		return emailId;
	}
	public void setEmailId(String emailId) {
		this.emailId = emailId;
	}
	public String getMobileNo() {
		return mobileNo;
	}
	public void setMobileNo(String mobileNo) {
		this.mobileNo = mobileNo;
	}
	@Override
	public String toString() {
		return "AddvaceReq [name=" + name + ", emailId=" + emailId + ", mobileNo=" + mobileNo + "]";
	}
	
	
}
