<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Edit Donor - Blood Donor Management</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
    <div class="navbar">
        <h2>Edit Donor Record</h2>
        <div>
            <a href="${pageContext.request.contextPath}/donor/dashboard">Back to Dashboard</a>
            <a href="${pageContext.request.contextPath}/logout">Logout</a>
        </div>
    </div>

    <div class="form-card">
        <h3>Update Donor #${editDonor.donorId}</h3>

        <c:if test="${not empty error}">
            <div class="alert alert-error">${error}</div>
        </c:if>

        <form action="${pageContext.request.contextPath}/donor/update" method="post">
            <input type="hidden" name="donorId" value="${editDonor.donorId}">

            <div class="form-group">
                <label>Full Name</label>
                <input type="text" name="fullName" value="${editDonor.fullName}" required>
            </div>
            <div class="form-group">
                <label>Email</label>
                <input type="email" name="email" value="${editDonor.email}" required>
            </div>
            <div class="form-group">
                <label>Blood Group</label>
                <select name="bloodGroup" required>
					    <option value="">-- Select Blood Group --</option>
                    <option value="A+" ${editDonor.bloodGroup == 'A+' ? 'selected' : ''}>A+</option>
                    <option value="A-" ${editDonor.bloodGroup == 'A-' ? 'selected' : ''}>A-</option>
                    <option value="B+" ${editDonor.bloodGroup == 'B+' ? 'selected' : ''}>B+</option>
                    <option value="B-" ${editDonor.bloodGroup == 'B-' ? 'selected' : ''}>B-</option>
                    <option value="O+" ${editDonor.bloodGroup == 'O+' ? 'selected' : ''}>O+</option>
                    <option value="O-" ${editDonor.bloodGroup == 'O-' ? 'selected' : ''}>O-</option>
                    <option value="AB+" ${editDonor.bloodGroup == 'AB+' ? 'selected' : ''}>AB+</option>
                    <option value="AB-" ${editDonor.bloodGroup == 'AB-' ? 'selected' : ''}>AB-</option></select>
            </div>
            <div class="form-group">
                <label>Mobile Number</label>
                <input type="text" name="mobileNumber" value="${editDonor.mobileNumber}" required>
            </div>
            <div class="form-group">
                <label>City</label>
                <input type="text" name="city" value="${editDonor.city}" required>
            </div>
            <div class="form-group">
                <label>Last Donation Date</label>
                <input type="date" name="lastDonationDate" value="${editDonor.lastDonationDate}">
            </div>
            <div class="form-group">
                <label>Availability</label>
                <select name="availability">
                    <option value="AVAILABLE" ${editDonor.availability == 'AVAILABLE' ? 'selected' : ''}>AVAILABLE</option>
                    <option value="UNAVAILABLE" ${editDonor.availability == 'UNAVAILABLE' ? 'selected' : ''}>UNAVAILABLE</option>
                </select>
            </div>
            <button type="submit" class="btn btn-primary">Update Donor</button>
        </form>
    </div>
</body>
</html>