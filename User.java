package com.bankapplication.sayali.model;

public class User {

	//Encapsulation
		 private int userId;
		 private String userName;
		 private String password;
		 private String address;
		 private String panNo;
		 private long mobileNo;
		 private String emailId;
		 private String adhaarCard;
		 
		public int getUserId() {
			return userId;
		}
		public void setUserId(int userId) {
			this.userId = userId;
		}
		public String getUserName() {
			return userName;
		}
		public void setUserName(String userName) {
			this.userName = userName;
		}
		public String getPassword() {
			return password;
		}
		public void setPassword(String password) {
			this.password = password;
		}
		public String getAddress() {
			return address;
		}
		public void setAddress(String address) {
			this.address = address;
		}
		public String getPanNo() {
			return panNo;
		}
		public void setPanNo(String panNo) {
			this.panNo = panNo;
		}
		public long getMobileNo() {
			return mobileNo;
		}
		public void setMobileNo(long mobileNo) {
			this.mobileNo = mobileNo;
		}
		public String getEmailId() {
			return emailId;
		}
		public void setEmailId(String emailId) {
			this.emailId = emailId;
		}
		public String getAdhaarCard() {
			return adhaarCard;
		}
		public void setAdhaarCard(String adhaarCard) {
			this.adhaarCard = adhaarCard;
		}
		@Override
		public String toString() {
			return "User [userId=" + userId + ", userName=" + userName + ", password=" + password + ", address="
					+ address + ", panNo=" + panNo + ", mobileNo=" + mobileNo + ", emailId=" + emailId + ", adhaarCard="
					+ adhaarCard + "]";
		}
		
		 
		
}
