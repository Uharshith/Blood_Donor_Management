package com.demo.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.demo.model.Donor;
import com.demo.util.DBConnection;

public class DonorDaoImpl implements DonorDao {

    @Override
    public Donor login(String email, String password) {
        String sql = "SELECT * FROM donors WHERE email = ? AND password = ?";
        try(Connection con = DBConnection.getConnection();
        	PreparedStatement ps = con.prepareStatement(sql);)
        {
        	ps.setString(1, email);
        	ps.setString(2, password);
        	try(ResultSet rs = ps.executeQuery();){
        	if(rs.next()) {
        		return mapRow(rs);
        	}
        	}
        }
        catch (SQLException e) {
        	System.out.print(e);
        }
        return null;
    }

    
    @Override
    public boolean addDonor(Donor donor) {
        String sql = "INSERT INTO donors (full_name, email, password, blood_group, mobile_number, city, last_donation_date, availability) "
                   + "VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, donor.getFullName());
            ps.setString(2, donor.getEmail());
            ps.setString(3, donor.getPassword());
            ps.setString(4, donor.getBloodGroup());
            ps.setString(5, donor.getMobileNumber());
            ps.setString(6, donor.getCity());
            ps.setDate(7, donor.getLastDonationDate());
            ps.setString(8, donor.getAvailability());

            return ps.executeUpdate() > 0;
            
        } 
        
        catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    @Override
    public Donor getDonorById(int donorId) {
        String sql = "SELECT * FROM donors WHERE donor_id = ?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, donorId);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return mapRow(rs);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    @Override
    public List<Donor> getAllDonors() {
        List<Donor> list = new ArrayList<>();
        String sql = "SELECT * FROM donors WHERE role = 'DONOR' ORDER BY donor_id DESC";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                list.add(mapRow(rs));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    @Override
    public boolean updateDonor(Donor donor) {
        String sql = "UPDATE donors SET full_name = ?, email = ?, blood_group = ?, mobile_number = ?, "
                   + "city = ?, last_donation_date = ?, availability = ? WHERE donor_id = ?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, donor.getFullName());
            ps.setString(2, donor.getEmail());
            ps.setString(3, donor.getBloodGroup());
            ps.setString(4, donor.getMobileNumber());
            ps.setString(5, donor.getCity());
            ps.setDate(6, donor.getLastDonationDate());
            ps.setString(7, donor.getAvailability());
            ps.setInt(8, donor.getDonorId());

            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    @Override
    public boolean deleteDonor(int donorId) {
        String sql = "DELETE FROM donors WHERE donor_id = ?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, donorId);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    @Override
    public List<Donor> searchDonors(String bloodGroup, String city, String availability) {
        List<Donor> list = new ArrayList<>();
        String sql = "SELECT * FROM donors WHERE role = 'DONOR' "
                   + "AND blood_group LIKE ? "
                   + "AND city LIKE ? "
                   + "AND availability LIKE ? "
                   + "ORDER BY donor_id DESC";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, (bloodGroup == null || bloodGroup.isEmpty()) ? "%" : bloodGroup);
            ps.setString(2, (city == null || city.isEmpty()) ? "%" : "%" + city.trim() + "%");
            ps.setString(3, (availability == null || availability.isEmpty()) ? "%" : availability);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    list.add(mapRow(rs));
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    @Override
    public boolean updateDonorProfile(Donor donor) {
        String sql = "UPDATE donors SET full_name = ?, mobile_number = ?, city = ?, "
                   + "last_donation_date = ?, availability = ? WHERE donor_id = ?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, donor.getFullName());
            ps.setString(2, donor.getMobileNumber());
            ps.setString(3, donor.getCity());
            ps.setDate(4, donor.getLastDonationDate());
            ps.setString(5, donor.getAvailability());
            ps.setInt(6, donor.getDonorId());

            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }
    
    
    
    private Donor mapRow(ResultSet rs) throws SQLException {
        Donor d = new Donor();
        d.setDonorId(rs.getInt("donor_id"));
        d.setFullName(rs.getString("full_name"));
        d.setEmail(rs.getString("email"));
        d.setPassword(rs.getString("password"));
        d.setBloodGroup(rs.getString("blood_group"));
        d.setMobileNumber(rs.getString("mobile_number"));
        d.setCity(rs.getString("city"));
        d.setLastDonationDate(rs.getDate("last_donation_date"));
        d.setAvailability(rs.getString("availability"));
        d.setRole(rs.getString("role"));
        return d;
    }
}