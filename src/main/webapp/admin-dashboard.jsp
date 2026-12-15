<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Admin Dashboard - Blood Donor Management</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
    <div class="navbar">
        <h2>Blood Bank Admin Dashboard</h2>
        <div>
            <span>Welcome, ${sessionScope.user.fullName}</span>
            <a href="${pageContext.request.contextPath}/add-donor.jsp">+ Add Donor</a>
            <a href="${pageContext.request.contextPath}/logout">Logout</a>
        </div>
    </div>

    <div class="container">
      
        <c:if test="${not empty param.error}">
            <div class="alert alert-error">${param.error}</div>
        </c:if>

        <div class="stats-row">
            <div class="stat-card">
                <h4>Matching / Total Donors</h4>
                <p>${totalCount}</p>
            </div>
            <div class="stat-card">
                <h4>Available Right Now</h4>
                <p>${availableCount}</p>
            </div>
        </div>

        <!-- Search & Filter Form (GET /donor/list) -->
        <form action="${pageContext.request.contextPath}/donor/list" method="get" class="filter-bar">
            <div class="filter-item">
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
            <div class="filter-item">
                <label>City</label>
                <input type="text" name="city" value="${selectedCity}" placeholder="e.g., Hyderabad">
            </div>
            <div class="filter-item">
                <label>Availability</label>
                <select name="availability">
                    <option value="">All Status</option>
                    <option value="AVAILABLE" ${selectedAvailability == 'AVAILABLE' ? 'selected' : ''}>AVAILABLE</option>
                    <option value="UNAVAILABLE" ${selectedAvailability == 'UNAVAILABLE' ? 'selected' : ''}>UNAVAILABLE</option>
                </select>
            </div>
            <div>
                <button type="submit" class="btn btn-primary" style="width:auto;">Search</button>
                <a href="${pageContext.request.contextPath}/donor/dashboard" class="btn btn-secondary">Reset</a>
            </div>
        </form>

        <!-- Donors Table -->
        <div class="table-wrapper">
            <table>
                <thead>
                    <tr>
                        <th>ID</th>
                        <th>Donor Name</th>
                        <th>Blood Group</th>
                        <th>Mobile</th>
                        <th>City</th>
                        <th>Last Donation</th>
                        <th>Status</th>
                        <th>Actions</th>
                    </tr>
                </thead>
                <tbody>
                    <c:forEach var="d" items="${donors}">
                        <tr>
                            <td>${d.donorId}</td>
                            <td>
                                <strong>${d.fullName}</strong><br>
                                <small style="color:#666;">${d.email}</small>
                            </td>
                            <td><span class="badge badge-blood">${d.bloodGroup}</span></td>
                            <td>${d.mobileNumber}</td>
                            <td>${d.city}</td>
                            <td>${empty d.lastDonationDate ? 'Never' : d.lastDonationDate}</td>
                            <td>
                                <span class="badge ${d.availability == 'AVAILABLE' ? 'badge-available' : 'badge-unavailable'}">
                                    ${d.availability}
                                </span>
                            </td>
                            <td>
                                <a href="${pageContext.request.contextPath}/donor/edit?id=${d.donorId}" class="btn btn-edit">Edit</a>
                                <a href="${pageContext.request.contextPath}/donor/delete?id=${d.donorId}"
                                   class="btn btn-delete"
                                   onclick="return confirm('Delete donor ${d.fullName}?');">Delete</a>
                            </td>
                        </tr>
                    </c:forEach>
                    <c:if test="${empty donors}">
                        <tr>
                            <td colspan="8" style="text-align:center; padding:24px; color:#777;">
                                No donors found matching your filter criteria.
                            </td>
                        </tr>
                    </c:if>
                </tbody>
            </table>
        </div>
    </div>
</body>
</html>