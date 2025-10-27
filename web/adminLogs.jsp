<%@ page contentType="text/html; charset=UTF-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html lang="vi">
<head>
    <meta charset="UTF-8">
    <title>Nhật ký hệ thống | Admin Logs</title>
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
        }
        .card-header {
            background: #0d6efd;
            color: white;
            font-weight: 500;
        }
        .table th {
            background-color: #e9ecef;
        }
        .search-bar {
            margin-bottom: 15px;
        }
        .btn-custom {
            border-radius: 8px;
        }
    </style>
</head>
<body>

<div class="container">
    <!-- Tiêu đề -->
    <div class="d-flex justify-content-between align-items-center mb-3">
        <h3 class="text-primary">🧾 Nhật ký hệ thống</h3>
        <a href="AdminController?action=dashboard" class="btn btn-outline-primary btn-sm">⬅️ Quay lại Dashboard</a>
    </div>

    <!-- Thanh tìm kiếm -->
    <form action="AdminController" method="get" class="search-bar d-flex">
        <input type="hidden" name="action" value="viewLogs">
        <input type="text" name="keyword" class="form-control me-2" placeholder="Tìm theo userID hoặc hành động..." value="${param.keyword}">
        <button type="submit" class="btn btn-primary btn-custom">🔍 Tìm</button>
    </form>

    <!-- Thông báo -->
    <c:if test="${not empty message}">
        <div class="alert alert-success">${message}</div>
    </c:if>
    <c:if test="${not empty error}">
        <div class="alert alert-danger">${error}</div>
    </c:if>

    <!-- Bảng nhật ký -->
    <div class="card mt-3">
        <div class="card-header">📜 Danh sách log hệ thống</div>
        <div class="card-body">
            <table class="table table-hover align-middle">
                <thead>
                    <tr>
                        <th>ID</th>
                        <th>UserID</th>
                        <th>Hành động</th>
                        <th>Thời gian</th>
                        <th></th>
                    </tr>
                </thead>
                <tbody>
                    <c:forEach var="l" items="${logList}">
                        <tr>
                            <td>${l.logID}</td>
                            <td>${l.userID}</td>
                            <td>${l.action}</td>
                            <td>${l.logDate}</td>
                            <td>
                                <a href="AdminController?action=deleteLog&id=${l.logID}" 
                                   class="btn btn-sm btn-danger btn-custom"
                                   onclick="return confirm('Bạn có chắc muốn xóa log này không?');">Xóa</a>
                            </td>
                        </tr>
                    </c:forEach>
                </tbody>
            </table>

            <c:if test="${empty logList}">
                <div class="text-center text-muted py-3">
                    Không có log nào được ghi nhận.
                </div>
            </c:if>
        </div>
    </div>

    <!-- Xóa toàn bộ log -->
    <div class="text-center mt-4">
        <a href="AdminController?action=deleteAllLogs"
           class="btn btn-outline-danger btn-custom"
           onclick="return confirm('Bạn có chắc muốn xóa TOÀN BỘ log hệ thống không?');">
           🗑️ Xóa toàn bộ log
        </a>
    </div>
</div>

<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>
