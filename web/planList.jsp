<%@ page contentType="text/html; charset=UTF-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html lang="vi">
<head>
    <meta charset="UTF-8">
    <title>Kế hoạch du lịch của bạn | Family Travel Plan</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet">
    <style>
        body {
            background: #f8f9fa;
            font-family: 'Segoe UI', sans-serif;
        }
        .container {
            margin-top: 40px;
        }
        .card {
            border-radius: 12px;
            box-shadow: 0 3px 10px rgba(0,0,0,0.05);
            transition: all 0.2s ease-in-out;
        }
        .card:hover {
            transform: translateY(-4px);
            box-shadow: 0 6px 14px rgba(0,0,0,0.08);
        }
        .header {
            background: #0d6efd;
            color: white;
            padding: 15px 20px;
            border-radius: 10px;
        }
        .btn-custom {
            border-radius: 8px;
        }
        .no-plan {
            text-align: center;
            padding: 40px;
            color: #888;
        }
    </style>
</head>
<body>

<div class="container">
    <!-- Phần tiêu đề -->
    <div class="header mb-4 d-flex justify-content-between align-items-center">
        <h3 class="m-0">🧳 Danh sách kế hoạch du lịch của bạn</h3>
        <a href="createPlan.jsp" class="btn btn-light btn-sm">+ Thêm kế hoạch mới</a>
    </div>

    <!-- Hiển thị thông báo nếu có -->
    <c:if test="${not empty message}">
        <div class="alert alert-success">${message}</div>
    </c:if>
    <c:if test="${not empty error}">
        <div class="alert alert-danger">${error}</div>
    </c:if>

    <!-- Kiểm tra danh sách kế hoạch -->
    <c:if test="${empty planList}">
        <div class="no-plan">
            <h5>Hiện bạn chưa có kế hoạch nào.</h5>
            <p>Hãy bắt đầu lên kế hoạch cho chuyến đi tiếp theo!</p>
        </div>
    </c:if>

    <!-- Danh sách kế hoạch -->
    <div class="row">
        <c:forEach var="p" items="${planList}">
            <div class="col-md-6 mb-4">
                <div class="card p-3">
                    <h5 class="text-primary mb-2">${p.planName}</h5>
                    <p class="mb-1"><strong>Thời gian:</strong> ${p.startDate} → ${p.endDate}</p>
                    <p class="mb-1"><strong>Ngân sách:</strong> ${p.budget} VNĐ</p>
                    <div class="d-flex justify-content-between mt-3">
                        <a href="PlanController?action=detail&id=${p.planID}" class="btn btn-sm btn-primary btn-custom">Chi tiết</a>
                        <a href="PlanController?action=delete&id=${p.planID}" class="btn btn-sm btn-danger btn-custom"
                           onclick="return confirm('Bạn có chắc muốn xóa kế hoạch này không?');">Xóa</a>
                    </div>
                </div>
            </div>
        </c:forEach>
    </div>

    <!-- Nút quay về -->
    <div class="mt-4 text-center">
        <a href="LoginController" class="btn btn-outline-secondary btn-custom">⬅️ Đăng xuất</a>
    </div>
</div>

<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>
