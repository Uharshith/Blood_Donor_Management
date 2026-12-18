<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Donor Profile - Blood Donor Management</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
    <style>
        .profile-card {
            max-width: 720px;
            margin: 40px auto;
            background: #ffffff;
            border-radius: 12px;
            box-shadow: 0 6px 20px rgba(0, 0, 0, 0.08);
            overflow: hidden;
        }
        .profile-header {
            background: linear-gradient(135deg, #c62828, #e53935);
            color: #fff;
            padding: 32px 28px;
            display: flex;
            align-items: center;
            justify-content: space-between;
            flex-wrap: wrap;
            gap: 16px;
        }
        .profile-title {
            display: flex;
            align-items: center;
            gap: 18px;
        }
        .blood-badge {
            width: 72px;
            height: 72px;
            border-radius: 50%;
            background: #fff;
            color: #c62828;
            display: flex;
            align-items: center;
            justify-content: center;
            font-size: 24px;
            font-weight: 700;
            box-shadow: 0 4px 10px rgba(0, 0, 0, 0.15);
        }
        .profile-title h2 {
            margin: 0 0 6px 0;
            font-size: 24px;
        }
        .profile-title p {
            margin: 0;
            opacity: 0.9;
            font-size: 14px;
        }
        .status-badge {
            padding: 6px 14px;
            border-radius: 20px;
            font-size: 13px;
            font-weight: 600;
            color: #fff;
        }
        .status-available {
            background: #2e7d32;
        }
        .status-unavailable {
            background: #616161;
        }
        .profile-body {
            padding: 28px;
        }
        .profile-grid {
            display: grid;
            grid-template-columns: repeat(2, 1fr);
            gap: 20px;
        }
        .info-item {
            background: #f8f9fa;
            padding: 14px 16px;
            border-radius: 8px;
            border-left: 4px solid #c62828;
        }
        .info-label {
            display: block;
            font-size: 12px;
            text-transform: uppercase;
            color: #666;
            letter-spacing: 0.5px;
            margin-bottom: 4px;
        }
        .info-value {
            font-size: 16px;
            font-weight: 600;
            color: #222;
        }
        .profile-actions {
            padding: 0 28px 28px;
            display: flex;
            justify-content: flex-end;
            gap: 12px;
        }
        @media (max-width: 600px) {
            .profile-grid {
                grid-template-columns: 1fr;
            }
        }
    </style>
</head>
<body>
    <div class="navbar">
        <h2>My Blood Donor Profile</h2>
        <div>
            <span>Blood Group: <strong>${sessionScope.user.bloodGroup}</strong></span>
            <a href="${pageContext.request.contextPath}/donor/dashboard">Dashboard</a>
            <a href="${pageContext.request.contextPath}/logout">Logout</a>
        </div>
    </div>

    <div class="profile-card">
        <div class="profile-header">
            <div class="profile-title">
                <div class="blood-badge">${sessionScope.user.bloodGroup}</div>
                <div>
                    <h2>${sessionScope.user.fullName}</h2>
                    <p>Donor ID: #${sessionScope.user.donorId}</p>
                </div>
            </div>
            <span class="status-badge ${sessionScope.user.availability == 'AVAILABLE' ? 'status-available' : 'status-unavailable'}">
                ${sessionScope.user.availability}
            </span>
        </div>

        <div class="profile-body">
            <c:if test="${not empty error}">
                <div class="alert alert-error">${error}</div>
            </c:if>

            <div class="profile-grid">
                <div class="info-item">
                    <span class="info-label">Email Address</span>
                    <span class="info-value">${sessionScope.user.email}</span>
                </div>
                <div class="info-item">
                    <span class="info-label">Mobile Number</span>
                    <span class="info-value">${sessionScope.user.mobileNumber}</span>
                </div>
                <div class="info-item">
                    <span class="info-label">City</span>
                    <span class="info-value">${sessionScope.user.city}</span>
                </div>
                <div class="info-item">
                    <span class="info-label">Last Donation Date</span>
                    <span class="info-value">
                        <c:choose>
                            <c:when test="${not empty sessionScope.user.lastDonationDate}">
                                ${sessionScope.user.lastDonationDate}
                            </c:when>
                            <c:otherwise>Not donated yet</c:otherwise>
                        </c:choose>
                    </span>
                </div>
            </div>
        </div>

        <div class="profile-actions">
            <a href="${pageContext.request.contextPath}/donor/dashboard" class="btn">Back</a>
            <a href="${pageContext.request.contextPath}/donor/profile/edit" class="btn btn-primary">Edit Profile</a>      
        </div>
    </div>
</body>
</html>