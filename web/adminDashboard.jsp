<%@ page contentType="text/html; charset=UTF-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html lang="vi">
<head>
    <meta charset="UTF-8">
    <title>Bảng điều khiển quản trị | Family Travel Plan</title>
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
            border-radius: 10px;
            box-shadow: 0 3px 10px rgba(0,0,0,0.08);
        }
        .card-header {
            background-color: #0d6efd;
            color: white;
            font-weight: 500;
        }
        .table th {
            background-color: #e9ecef;
        }
        .btn-custom {
            border-radius: 8px;
        }
        .section-title {
            color: #0d6efd;
            font-weight: 600;
            margin-bottom: 15px;
        }
    </style>
</head>
<body>

<div class="container">
    <h2 class="text-center text-primary mb-4">🛠️ BẢNG ĐIỀU KHIỂN QUẢN TRỊ</h2>

    <!-- THÔNG BÁO -->
    <c:if test="${not empty message}">
        <div class="alert alert-success">${message}</div>
    </c:if>
    <c:if test="${not empty error}">
        <div class="alert alert-danger">${error}</div>
    </c:if>

    <div class="row g-4">
        <!-- 1️⃣ DANH SÁCH NGƯỜI DÙNG -->
        <div class="col-md-4">
            <div class="card">
                <div class="card-header">👤 Người dùng</div>
                <div class="card-body">
                    <table class="table table-sm table-striped">
                        <thead>
                            <tr>
                                <th>ID</th>
                                <th>Tên</th>
                                <th>Vai trò</th>
                                <th></th>
                            </tr>
                        </thead>
                        <tbody>
                            <c:forEach var="u" items="${userList}">
                                <tr>
                                    <td>${u.userID}</td>
                                    <td>${u.fullname}</td>
                                    <td>${u.role}</td>
                                    <td>
                                        <a href="AdminController?action=deleteUser&id=${u.userID}" 
                                           class="btn btn-danger btn-sm btn-custom"
                                           onclick="return confirm('Xóa người dùng này?');">Xóa</a>
                                    </td>
                                </tr>
                            </c:forEach>
                        </tbody>
                    </table>
                    <button class="btn btn-primary btn-sm mt-2" data-bs-toggle="modal" data-bs-target="#addUserModal">+ Thêm người dùng</button>
                </div>
            </div>
        </div>

        <!-- 2️⃣ DANH SÁCH KẾ HOẠCH -->
        <div class="col-md-4">
            <div class="card">
                <div class="card-header">📅 Kế hoạch du lịch</div>
                <div class="card-body">
                    <table class="table table-sm table-striped">
                        <thead>
                            <tr>
                                <th>Tên</th>
                                <th>Ngân sách</th>
                            </tr>
                        </thead>
                        <tbody>
                            <c:forEach var="p" items="${planList}" varStatus="status">
                                <c:if test="${status.index < 5}">
                                    <tr>
                                        <td>${p.planName}</td>
                                        <td>${p.budget}</td>
                                    </tr>
                                </c:if>
                            </c:forEach>
                        </tbody>
                    </table>
                    <a href="PlanController?action=list" class="btn btn-outline-primary btn-sm">Xem tất cả</a>
                </div>
            </div>
        </div>

        <!-- 3️⃣ NHẬT KÝ HỆ THỐNG -->
        <div class="col-md-4">
            <div class="card">
                <div class="card-header">🧾 Nhật ký hệ thống</div>
                <div class="card-body">
                    <table class="table table-sm table-striped">
                        <thead>
                            <tr>
                                <th>Người dùng</th>
                                <th>Hành động</th>
                            </tr>
                        </thead>
                        <tbody>
                            <c:forEach var="l" items="${logList}" varStatus="status">
                                <c:if test="${status.index < 5}">
                                    <tr>
                                        <td>${l.userID}</td>
                                        <td>${l.action}</td>
                                    </tr>
                                </c:if>
                            </c:forEach>
                        </tbody>
                    </table>
                    <a href="AdminController?action=viewLogs" class="btn btn-outline-secondary btn-sm">Xem toàn bộ log</a>
                </div>
            </div>
        </div>
    </div>

    <!-- 4️⃣ Nút quay về -->
    <div class="text-center mt-4">
        <a href="LoginController" class="btn btn-outline-danger btn-custom">⬅️ Đăng xuất</a>
    </div>
</div>

<!-- Modal thêm người dùng mới -->
<div class="modal fade" id="addUserModal" tabindex="-1" aria-labelledby="addUserLabel" aria-hidden="true">
  <div class="modal-dialog">
    <div class="modal-content">
      <form action="AdminController" method="post">
        <div class="modal-header">
          <h5 class="modal-title" id="addUserLabel">Thêm người dùng mới</h5>
          <button type="button" class="btn-close" data-bs-dismiss="modal" aria-label="Close"></button>
        </div>
        <div class="modal-body">
            <input type="hidden" name="action" value="addUser">
            <div class="mb-3">
                <label class="form-label">Tên đăng nhập</label>
                <input type="text" name="username" class="form-control" required>
            </div>
            <div class="mb-3">
                <label class="form-label">Mật khẩu</label>
                <input type="password" name="password" class="form-control" required>
            </div>
            <div class="mb-3">
                <label class="form-label">Họ tên</label>
                <input type="text" name="fullname" class="form-control" required>
            </div>
            <div class="mb-3">
                <label class="form-label">Email</label>
                <input type="email" name="email" class="form-control" required>
            </div>
            <div class="mb-3">
                <label class="form-label">Vai trò</label>
                <select name="role" class="form-select">
                    <option value="member">member</option>
                    <option value="admin">admin</option>
                </select>
            </div>
        </div>
        <div class="modal-footer">
          <button type="button" class="btn btn-secondary" data-bs-dismiss="modal">Hủy</button>
          <button type="submit" class="btn btn-primary">Thêm</button>
        </div>
      </form>
    </div>
  </div>
</div>

<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>
