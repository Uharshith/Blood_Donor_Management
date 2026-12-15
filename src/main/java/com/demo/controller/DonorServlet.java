package com.demo.controller;

import java.io.IOException;
import java.sql.Date;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.demo.exception.DonorException;
import com.demo.model.Donor;
import com.demo.service.DonorService;
import com.demo.service.DonorServiceImpl;

@WebServlet("/donor/*")
public class DonorServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private final DonorService donorService = new DonorServiceImpl();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        String path = req.getPathInfo(); // e.g., "/dashboard", "/list", "/edit", "/delete"
        if (path == null) {
            path = "/dashboard";
        }

        HttpSession session = req.getSession(false);
        Donor user = (Donor) session.getAttribute("user");

        try {
            switch (path) {
                case "/dashboard":
                    if ("ADMIN".equalsIgnoreCase(user.getRole())) {
                        List<Donor> allDonors = donorService.getAllDonors();
                        long availableCount = allDonors.stream()
                                .filter(d -> "AVAILABLE".equalsIgnoreCase(d.getAvailability()))
                                .count();
                        req.setAttribute("donors", allDonors);
                        req.setAttribute("totalCount", allDonors.size());
                        req.setAttribute("availableCount", availableCount);
                        req.getRequestDispatcher("/admin-dashboard.jsp").forward(req, res);
                    } else {
                        // Refresh donor details from DB so profile is always up-to-date
                        Donor freshDonor = donorService.getDonorById(user.getDonorId());
                        session.setAttribute("user", freshDonor);
                        req.getRequestDispatcher("/donor-dashboard.jsp").forward(req, res);
                    }
                    break;

                case "/list":
                    String bloodGroup = req.getParameter("bloodGroup");
                    String city = req.getParameter("city");
                    String availability = req.getParameter("availability");

                    List<Donor> filtered = donorService.searchDonors(bloodGroup, city, availability);
                    long availableCount = filtered.stream()
                            .filter(d -> "AVAILABLE".equalsIgnoreCase(d.getAvailability()))
                            .count();

                    req.setAttribute("donors", filtered);
                    req.setAttribute("totalCount", filtered.size());
                    req.setAttribute("availableCount", availableCount);
                    req.setAttribute("selectedBloodGroup", bloodGroup);
                    req.setAttribute("selectedCity", city);
                    req.setAttribute("selectedAvailability", availability);
                    req.getRequestDispatcher("/admin-dashboard.jsp").forward(req, res);
                    break;

                case "/edit":
                    int editId = Integer.parseInt(req.getParameter("id"));
                    Donor editDonor = donorService.getDonorById(editId);
                    req.setAttribute("editDonor", editDonor);
                    req.getRequestDispatcher("/edit-donor.jsp").forward(req, res);
                    break;

                case "/delete":
                    int deleteId = Integer.parseInt(req.getParameter("id"));
                    donorService.deleteDonor(deleteId);
                    res.sendRedirect(req.getContextPath() + "/donor/dashboard");
                    break;

                default:
                    res.sendRedirect(req.getContextPath() + "/donor/dashboard");
                    break;
            }
        } catch (DonorException e) {
            res.sendRedirect(req.getContextPath() + "/donor/dashboard?error=" + e.getMessage());
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        String path = req.getPathInfo();
        if (path == null) {
            res.sendRedirect(req.getContextPath() + "/donor/dashboard");
            return;
        }

        switch (path) {
            case "/add":
                handleAdminAdd(req, res);
                break;
            case "/update":
                handleAdminUpdate(req, res);
                break;
            case "/profile":
                handleDonorProfileUpdate(req, res);
                break;
            default:
                res.sendRedirect(req.getContextPath() + "/donor/dashboard");
                break;
        }
    }

    private void handleAdminAdd(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {
        Donor donor = new Donor();
        donor.setFullName(req.getParameter("fullName"));
        donor.setEmail(req.getParameter("email"));
        donor.setPassword(req.getParameter("password"));
        donor.setBloodGroup(req.getParameter("bloodGroup"));
        donor.setMobileNumber(req.getParameter("mobileNumber"));
        donor.setCity(req.getParameter("city"));

        String lastDate = req.getParameter("lastDonationDate");
        if (lastDate != null && !lastDate.trim().isEmpty()) {
            donor.setLastDonationDate(Date.valueOf(lastDate));
        }

        donor.setAvailability(req.getParameter("availability"));
        donor.setRole("DONOR");

        try {
            donorService.registerOrAddDonor(donor);
            res.sendRedirect(req.getContextPath() + "/donor/dashboard");   
        } catch (DonorException e) {
            req.setAttribute("error", e.getMessage());
            req.setAttribute("donor", donor);
            req.getRequestDispatcher("/add-donor.jsp").forward(req, res);
        }
    }

    private void handleAdminUpdate(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {
        Donor donor = new Donor();
        donor.setDonorId(Integer.parseInt(req.getParameter("donorId")));
        donor.setFullName(req.getParameter("fullName"));
        donor.setEmail(req.getParameter("email"));
        donor.setBloodGroup(req.getParameter("bloodGroup"));
        donor.setMobileNumber(req.getParameter("mobileNumber"));
        donor.setCity(req.getParameter("city"));

        String lastDate = req.getParameter("lastDonationDate");
        if (lastDate != null && !lastDate.trim().isEmpty()) {
            donor.setLastDonationDate(Date.valueOf(lastDate));
        }

        donor.setAvailability(req.getParameter("availability"));

        try {
            donorService.updateDonor(donor);
            res.sendRedirect(req.getContextPath() + "/donor/dashboard");
        } catch (DonorException e) {
            req.setAttribute("error", e.getMessage());
            req.setAttribute("editDonor", donor);
            req.getRequestDispatcher("/edit-donor.jsp").forward(req, res);
        }
    }

    private void handleDonorProfileUpdate(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {
        HttpSession session = req.getSession(false);
        Donor currentUser = (Donor) session.getAttribute("user");

        Donor donor = new Donor();
        donor.setDonorId(currentUser.getDonorId());
        donor.setFullName(req.getParameter("fullName"));
        donor.setMobileNumber(req.getParameter("mobileNumber"));
        donor.setCity(req.getParameter("city"));

        String lastDate = req.getParameter("lastDonationDate");
        if (lastDate != null && !lastDate.trim().isEmpty()) {
            donor.setLastDonationDate(Date.valueOf(lastDate));
        }

        donor.setAvailability(req.getParameter("availability"));
  
        try {
            donorService.updateDonorProfile(donor);
            res.sendRedirect(req.getContextPath() + "/donor/dashboard");
        } catch (DonorException e) {
            req.setAttribute("error", e.getMessage());
            req.getRequestDispatcher("/donor-dashboard.jsp").forward(req, res);
        }
    }
}