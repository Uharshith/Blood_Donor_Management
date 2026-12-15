<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Donor Registration - Blood Donor Management</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
    <div class="auth-card">
        <h3>Register as Blood Donor</h3>

        <c:if test="${not empty error}">
            <div class="alert alert-error">${error}</div>
        </c:if>

        <form action="${pageContext.request.contextPath}/register" method="post">
            <div class="form-group">
                <label>Full Name</label>
                <input type="text" name="fullName" value="${donor.fullName}" required>
            </div>
            <div class="form-group">
                <label>Email Address</label>
                <input type="email" name="email" value="${donor.email}" required>
            </div>
            <div class="form-group">
                <label>Password (min 6 characters)</label>
                <input type="password" name="password" required>
            </div>
            <div class="form-group">
                <label>Blood Group</label>
                <select name="bloodGroup" required>
					    <option value="">-- Select Blood Group --</option>
					    <option value="A+" ${donor.bloodGroup == 'A+' ? 'selected' : ''}>A+</option>
					    <option value="A-" ${donor.bloodGroup == 'A-' ? 'selected' : ''}>A-</option>
					    <option value="B+" ${donor.bloodGroup == 'B+' ? 'selected' : ''}>B+</option>
					    <option value="B-" ${donor.bloodGroup == 'B-' ? 'selected' : ''}>B-</option>
					    <option value="O+" ${donor.bloodGroup == 'O+' ? 'selected' : ''}>O+</option>
					    <option value="O-" ${donor.bloodGroup == 'O-' ? 'selected' : ''}>O-</option>
					    <option value="AB+" ${donor.bloodGroup == 'AB+' ? 'selected' : ''}>AB+</option>
					    <option value="AB-" ${donor.bloodGroup == 'AB-' ? 'selected' : ''}>AB-</option>
				</select>
            </div>
            <div class="form-group">
                <label>Mobile Number</label>
                <input type="text" name="mobileNumber" value="${donor.mobileNumber}" placeholder="10-digit mobile number" required>
            </div>
            <div class="form-group">
                <label>City</label>
                <input type="text" name="city" value="${donor.city}" required>
            </div>
            <div class="form-group">
                <label>Last Donation Date (Optional)</label>
                <input type="date" name="lastDonationDate" value="${donor.lastDonationDate}">
            </div>
            <button type="submit" class="btn btn-primary">Register</button>
        </form>

        <div class="text-center">
            Already registered? <a href="${pageContext.request.contextPath}/login.jsp">Login here</a>
        </div>
    </div>
</body>
</html>