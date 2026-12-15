package com.demo.dao;

import java.util.List;
import com.demo.model.Donor;

public interface DonorDao {

    // 1. Auth (Admin & Donor login)
    Donor login(String email, String password);

    // 2. Core CRUD Operations
    boolean addDonor(Donor donor);
    Donor getDonorById(int donorId);
    List<Donor> getAllDonors();
    boolean updateDonor(Donor donor);
    boolean deleteDonor(int donorId);

    // 3. Domain-Specific Operations (Search + Donor Self-Update)
    List<Donor> searchDonors(String bloodGroup, String city, String availability);
    boolean updateDonorProfile(Donor donor);
}