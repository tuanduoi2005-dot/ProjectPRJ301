<%@ page contentType="text/html; charset=UTF-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html lang="vi">
<head>
    <meta charset="UTF-8">
    <title>Chi tiết kế hoạch du lịch | Family Travel Plan</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet">
    <style>
        body {
            background-color: #f8f9fa;
            font-family: 'Segoe UI', sans-serif;
        }
        .container {
            margin-top: 40px;
        }
        .plan-header {
            background: #0d6efd;
            color: white;
            padding: 20px;
            border-radius: 12px;
        }
        .activity-card {
            background: #fff;
            border-radius: 10px;
            box-shadow: 0 2px 8px rgba(0,0,0,0.05);
            padding: 15px;
            margin-bottom: 15px;
        }
        .btn-back {
            border-radius: 8px;
        }
        .summary-box {
            background: #ffffff;
            border-left: 5px solid #0d6efd;
            padding: 15px;
            border-radius: 10px;
            margin-top: 25px;
        }
    </style>
</head>
<body>

<div class="container">
    <!-- Phần tiêu đề kế hoạch -->
    <div class="plan-header mb-4">
        <h2>${plan.planName}</h2>
        <p class="mb-1">
            <strong>Thời gian:</strong> ${plan.startDate} → ${plan.endDate}
        </p>
        <p class="mb-1">
            <strong>Ngân sách:</strong> ${plan.budget} VNĐ
        </p>
        <p class="mb-0">
            <strong>Người tạo:</strong> ${plan.createdBy}
        </p>
    </div>

    <!-- Phần danh sách hoạt động -->
    <h4 class="mb-3">📅 Danh sách hoạt động</h4>
    <c:if test="${empty activityList}">
        <div class="alert alert-warning">Chưa có hoạt động nào cho kế hoạch này.</div>
    </c:if>

    <c:forEach var="a" items="${activityList}">
        <div class="activity-card">
            <h5 class="text-primary mb-1">${a.description}</h5>
            <p class="mb-1"><strong>Địa điểm:</strong> ${a.location}</p>
            <p class="mb-1"><strong>Ngày hoạt động:</strong> ${a.activityDate}</p>
            <p class="mb-0"><strong>Chi phí:</strong> ${a.cost} VNĐ</p>
        </div>
    </c:forEach>

    <!-- Tổng chi phí -->
    <div class="summary-box">
        <h5>💰 Tổng chi phí kế hoạch</h5>
        <p>
            <c:set var="totalCost" value="0" />
            <c:forEach var="a" items="${activityList}">
                <c:set var="totalCost" value="${totalCost + a.cost}" />
            </c:forEach>
            <strong>${totalCost} VNĐ</strong>
        </p>
    </div>

    <!-- Nút quay lại -->
    <div class="mt-4">
        <a href="PlanController?action=list" class="btn btn-secondary btn-back">⬅️ Quay lại danh sách kế hoạch</a>
    </div>
</div>

<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>
