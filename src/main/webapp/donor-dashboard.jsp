<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Donor Profile - Blood Donor Management</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
    <div class="navbar">
        <h2>My Blood Donor Profile</h2>
        <div>
            <span>Blood Group: <strong>${sessionScope.user.bloodGroup}</strong></span>
            <a href="${pageContext.request.contextPath}/logout">Logout</a>
        </div>
    </div>

    <div class="form-card">
        <h3>Update My Availability &amp; Contact Details</h3>

        <c:if test="${not empty error}">
            <div class="alert alert-error">${error}</div>
        </c:if>

        <form action="${pageContext.request.contextPath}/donor/profile" method="post">
            <div class="form-group">
                <label>Email</label>
                <input type="email" value="${sessionScope.user.email}" disabled>
            </div>
            <div class="form-group">
                <label>Blood Group </label>
                <input type="text" value="${sessionScope.user.bloodGroup}" disabled>
            </div>
            <div class="form-group">
                <label>Full Name</label>
                <input type="text" name="fullName" value="${sessionScope.user.fullName}" required>
            </div>
            <div class="form-group">
                <label>Mobile Number</label>
                <input type="text" name="mobileNumber" value="${sessionScope.user.mobileNumber}" required>
            </div>
            <div class="form-group">
                <label>City</label>
                <input type="text" name="city" value="${sessionScope.user.city}" required>
            </div>
            <div class="form-group">
                <label>Last Donation Date</label>
                <input type="date" name="lastDonationDate" value="${sessionScope.user.lastDonationDate}">
            </div>
            <div class="form-group">
                <label>Current Availability Status</label>
                <select name="availability">
                    <option value="AVAILABLE" ${sessionScope.user.availability == 'AVAILABLE' ? 'selected' : ''}>AVAILABLE</option>
                    <option value="UNAVAILABLE" ${sessionScope.user.availability == 'UNAVAILABLE' ? 'selected' : ''}>UNAVAILABLE</option>
                </select>
            </div>
            <button type="submit" class="btn btn-primary">Update My Profile</button>
        </form>
    </div>
</body>
</html>