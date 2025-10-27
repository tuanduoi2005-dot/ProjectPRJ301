<%@ page contentType="text/html; charset=UTF-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html lang="vi">
<head>
    <meta charset="UTF-8">
    <title>Thêm kế hoạch du lịch mới | Family Travel Plan</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet">
    <style>
        body {
            background: #f8f9fa;
            font-family: 'Segoe UI', sans-serif;
        }
        .container {
            max-width: 650px;
            margin-top: 50px;
            background: #fff;
            padding: 35px;
            border-radius: 12px;
            box-shadow: 0 3px 10px rgba(0,0,0,0.1);
        }
        .form-title {
            color: #0d6efd;
            font-weight: 600;
            margin-bottom: 25px;
            text-align: center;
        }
        .btn-custom {
            border-radius: 8px;
        }
    </style>
</head>
<body>

<div class="container">
    <h3 class="form-title">🧳 Thêm kế hoạch du lịch mới</h3>

    <!-- Hiển thị lỗi nếu có -->
    <c:if test="${not empty error}">
        <div class="alert alert-danger">${error}</div>
    </c:if>

    <!-- Form thêm kế hoạch -->
    <form action="PlanController" method="post">
        <div class="mb-3">
            <label class="form-label">Tên kế hoạch</label>
            <input type="text" name="planName" class="form-control" placeholder="Nhập tên kế hoạch..." required>
        </div>

        <div class="mb-3">
            <label class="form-label">Ngày bắt đầu</label>
            <input type="date" name="startDate" class="form-control" required>
        </div>

        <div class="mb-3">
            <label class="form-label">Ngày kết thúc</label>
            <input type="date" name="endDate" class="form-control" required>
        </div>

        <div class="mb-3">
            <label class="form-label">Ngân sách (VNĐ)</label>
            <input type="number" name="budget" class="form-control" placeholder="Nhập ngân sách dự kiến..." required>
        </div>

        <div class="d-flex justify-content-between mt-4">
            <a href="PlanController?action=list" class="btn btn-secondary btn-custom">⬅️ Quay lại</a>
            <button type="submit" class="btn btn-primary btn-custom">💾 Lưu kế hoạch</button>
        </div>
    </form>
</div>

<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>
