package com.demo.service;

import java.util.List;
import com.demo.exception.DonorException;
import com.demo.model.Donor;

public interface DonorService {
    Donor authenticate(String email, String password) throws DonorException;
    
    boolean registerOrAddDonor(Donor donor) throws DonorException;
    
    Donor getDonorById(int donorId) throws DonorException;
    
    List<Donor> getAllDonors();
    
    List<Donor> searchDonors(String bloodGroup, String city, String availability);
    
    boolean updateDonor(Donor donor) throws DonorException;
    
    boolean updateDonorProfile(Donor donor) throws DonorException;
    
    boolean deleteDonor(int donorId) throws DonorException;
}