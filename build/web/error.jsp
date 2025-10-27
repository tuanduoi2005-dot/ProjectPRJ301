<%@ page contentType="text/html; charset=UTF-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html lang="vi">
<head>
    <meta charset="UTF-8">
    <title>Lỗi hệ thống | Family Travel Plan</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet">
    <style>
        body {
            background: linear-gradient(to right, #f8f9fa, #e9ecef);
            height: 100vh;
            display: flex;
            justify-content: center;
            align-items: center;
            font-family: 'Segoe UI', sans-serif;
        }
        .error-box {
            background: #fff;
            padding: 40px;
            border-radius: 15px;
            box-shadow: 0px 0px 15px rgba(0,0,0,0.1);
            max-width: 600px;
            text-align: center;
        }
        .error-code {
            font-size: 80px;
            font-weight: 700;
            color: #dc3545;
        }
        .btn-custom {
            border-radius: 10px;
            font-weight: 500;
        }
    </style>
</head>
<body>
    <div class="error-box">
        <div class="error-code">⚠️ 404</div>
        <h3 class="mb-3 text-danger">Đã xảy ra lỗi hoặc bạn không có quyền truy cập!</h3>
        <p class="text-muted mb-4">
            Có thể phiên đăng nhập của bạn đã hết hạn, hoặc bạn đang cố truy cập vào một khu vực không được phép.
        </p>

        <c:if test="${not empty errorMessage}">
            <div class="alert alert-warning">${errorMessage}</div>
        </c:if>

        <div class="d-flex justify-content-center gap-3 mt-4">
            <a href="LoginController" class="btn btn-primary btn-custom">⬅️ Quay lại đăng nhập</a>
            <a href="PlanController" class="btn btn-outline-secondary btn-custom">🏠 Trang chủ</a>
        </div>
    </div>
</body>
</html>
