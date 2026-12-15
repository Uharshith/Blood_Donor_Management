package com.demo.model;

import java.sql.Date;

public class Donor {
    private int donorId;
    private String fullName;
    private String email;
    private String password;
    private String bloodGroup;
    private String mobileNumber;
    private String city;
    private Date lastDonationDate;
    private String availability;
    private String role;

    public Donor() {
    	
    	
    }

    public Donor(int donorId, String fullName, String email, String password, String bloodGroup,
                 String mobileNumber, String city, Date lastDonationDate, String availability, String role) {
        this.donorId = donorId;
        this.fullName = fullName;
        this.email = email;
        this.password = password;
        this.bloodGroup = bloodGroup;
        this.mobileNumber = mobileNumber;
        this.city = city;
        this.lastDonationDate = lastDonationDate;
        this.availability = availability;
        this.role = role;
    }

    public int getDonorId() { return donorId; }
    public void setDonorId(int donorId) { this.donorId = donorId; }

    public String getFullName() { return fullName; }
    public void setFullName(String fullName) { this.fullName = fullName; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }

    public String getBloodGroup() { return bloodGroup; }
    public void setBloodGroup(String bloodGroup) { this.bloodGroup = bloodGroup; }

    public String getMobileNumber() { return mobileNumber; }
    public void setMobileNumber(String mobileNumber) { this.mobileNumber = mobileNumber; }

    public String getCity() { return city; }
    public void setCity(String city) 
    { 
    	this.city = city; 
    	}

    public Date getLastDonationDate()
    { 
    	return lastDonationDate; 
    	}
    public void setLastDonationDate(Date lastDonationDate) 
    { 
    	this.lastDonationDate = lastDonationDate; 
    	}

    public String getAvailability() 
    { 
    	return availability;
    	}
    public void setAvailability(String availability) { 
    	this.availability = availability; 
    	}

    public String getRole() { 
    	
    	return role; 
    }
    
    public void setRole(String role) 
    {
    	this.role = role;
    	
    }

	@Override
	public String toString() {
		return "Donor [donorId=" + donorId + ", fullName=" + fullName + ", email=" + email + ", password=" + password
				+ ", bloodGroup=" + bloodGroup + ", mobileNumber=" + mobileNumber + ", city=" + city
				+ ", lastDonationDate=" + lastDonationDate + ", availability=" + availability + ", role=" + role + "]";
	}
    
    
}