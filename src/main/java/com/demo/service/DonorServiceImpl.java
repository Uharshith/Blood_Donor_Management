package com.demo.service;

import java.sql.SQLException;
import java.util.Arrays;
import java.util.List;

import com.demo.dao.DonorDao;
import com.demo.dao.DonorDaoImpl;
import com.demo.exception.DonorException;
import com.demo.model.Donor;

public class DonorServiceImpl implements DonorService {

    private final DonorDao donorDAO = new DonorDaoImpl();

    private static final List<String> VALID_BLOOD_GROUPS = Arrays.asList(
    		
        "A+", "A-", "B+", "B-", "O+", "O-", "AB+", "AB-"
    );
    
    
    private static final String EMAIL_REGEX = "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$";
    
    private static final String MOBILE_REGEX = "^[6-9][0-9]{9}$";

    
    @Override
    public Donor authenticate(String email, String password) throws DonorException {
        if (email == null || email.trim().isEmpty() || password == null || password.trim().isEmpty()) {
            throw new DonorException("Email and password are required.");
        }
        
        Donor donor = donorDAO.login(email.trim(), password.trim());
        
        if (donor == null) {
        	
            throw new DonorException("Invalid email or password.");
        }
        
        return donor;
    }

    @Override
    public boolean registerOrAddDonor(Donor donor) throws DonorException {
    	
        validateDonor(donor, true);
        
        try {
            boolean saved = donorDAO.addDonor(donor);
            if (!saved) {
                throw new DonorException("Unable to register donor. Email may already exist.");
            }
            return true;
        } catch (Exception e) {
            if (isDuplicateKey(e)) {
                throw new DonorException("Email is already registered. Please use another email.", e);
            }
            throw new DonorException("Failed to add donor: " + e.getMessage(), e);
        }
    }

    @Override
    public Donor getDonorById(int donorId) throws DonorException {
        if (donorId <= 0) {
            throw new DonorException("Invalid donor ID.");
        }
        Donor donor = donorDAO.getDonorById(donorId);
        if (donor == null) {
            throw new DonorException("Donor not found.");
        }
        return donor;
    }

    @Override
    public List<Donor> getAllDonors() {
        return donorDAO.getAllDonors();
    }

    @Override
    public List<Donor> searchDonors(String bloodGroup, String city, String availability) {
        return donorDAO.searchDonors(bloodGroup, city, availability);
    }

    @Override
    public boolean updateDonor(Donor donor) throws DonorException {
        if (donor.getDonorId() <= 0) {
            throw new DonorException("Invalid donor ID.");
        }
        validateDonor(donor, false);
        try {
            boolean updated = donorDAO.updateDonor(donor);
            if (!updated) {
                throw new DonorException("Failed to update donor record.");
            }
            return true;
        } catch (Exception e) {
            if (isDuplicateKey(e)) {
                throw new DonorException("Another donor already uses this email.", e);
            }
            throw new DonorException("Error updating donor: " + e.getMessage(), e);
        }
    }

    @Override
    public boolean updateDonorProfile(Donor donor) throws DonorException {
        if (donor.getDonorId() <= 0) {
            throw new DonorException("Invalid donor ID.");
        }
        if (donor.getFullName() == null || donor.getFullName().trim().isEmpty()) {
            throw new DonorException("Full name is required.");
        }
        if (donor.getMobileNumber() == null || !donor.getMobileNumber().trim().matches(MOBILE_REGEX)) {
            throw new DonorException("Enter a valid 10-digit Indian mobile number.");
        }
        if (donor.getCity() == null || donor.getCity().trim().isEmpty()) {
            throw new DonorException("City is required.");
        }
        return donorDAO.updateDonorProfile(donor);
    }

    @Override
    public boolean deleteDonor(int donorId) throws DonorException {
        if (donorId <= 0) {
            throw new DonorException("Invalid donor ID.");
        }
        return donorDAO.deleteDonor(donorId);
    }
    
    

    private void validateDonor(Donor donor, boolean checkPassword) throws DonorException {
    	
        if (donor == null) {
        	
            throw new DonorException("Donor details cannot be empty.");
        }
        
        if (donor.getFullName() == null || donor.getFullName().trim().length() < 2) {
        	
            throw new DonorException("Full name must be at least 2 characters.");
        }
        
        if (donor.getEmail() == null || !donor.getEmail().trim().matches(EMAIL_REGEX)) {
        	
            throw new DonorException("Please enter a valid email address.");
        }
        
        if (checkPassword && (donor.getPassword() == null || donor.getPassword().trim().length() < 6)) {
        	
            throw new DonorException("Password must be at least 6 characters.");
        }
        
        if (donor.getBloodGroup() == null || !VALID_BLOOD_GROUPS.contains(donor.getBloodGroup())) {
        	
            throw new DonorException("Please select a valid blood group.");
        }
        
        if (donor.getMobileNumber() == null || !donor.getMobileNumber().trim().matches(MOBILE_REGEX)) {
        	
            throw new DonorException("Enter a valid 10-digit mobile number starting with 6-9.");
        }
        
        if (donor.getCity() == null || donor.getCity().trim().isEmpty()) {
        	
            throw new DonorException("City is required.");
            
        }
    }
    
    

    private boolean isDuplicateKey(Throwable t) {
        Throwable current = t;
        while (current != null) {
            if (current instanceof SQLException) {
                SQLException sqlEx = (SQLException) current;
                if ("23000".equals(sqlEx.getSQLState()) || sqlEx.getErrorCode() == 1062) {
                    return true;
                }
            }
            current = current.getCause();
        }
        return false;
    }
}