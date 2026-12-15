package com.demo.controller;

import java.io.IOException;
import java.sql.Date;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.demo.exception.DonorException;
import com.demo.model.Donor;
import com.demo.service.DonorService;
import com.demo.service.DonorServiceImpl;

@WebServlet("/register")
public class RegisterServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private final DonorService donorService = new DonorServiceImpl();

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse res)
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

        donor.setAvailability("AVAILABLE");
        donor.setRole("DONOR");

        try {
            donorService.registerOrAddDonor(donor);
            res.sendRedirect(req.getContextPath() + "/login.jsp");
        } catch (DonorException e) {
            req.setAttribute("error", e.getMessage());
            req.setAttribute("donor", donor);
            req.getRequestDispatcher("/register.jsp").forward(req, res);
        }
    }
}