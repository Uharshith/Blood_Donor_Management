package com.demo.controller;

import java.io.IOException;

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

@WebServlet("/login")
public class LoginServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private final DonorService donorService = new DonorServiceImpl();

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        String email = req.getParameter("email");
        String password = req.getParameter("password");

        try {
            Donor user = donorService.authenticate(email, password);

            HttpSession session = req.getSession(true);  
            session.setAttribute("user", user);
            
            res.sendRedirect(req.getContextPath() + "/donor/dashboard");
        } catch (DonorException e) {
            req.setAttribute("error", e.getMessage());
            req.getRequestDispatcher("/login.jsp").forward(req, res);
        }
    }
}