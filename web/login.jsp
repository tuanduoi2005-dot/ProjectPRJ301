<%@ page contentType="text/html; charset=UTF-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html lang="vi">
<head>
    <meta charset="UTF-8">
    <title>Đăng nhập | Family Travel Plan</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet">
    <style>
        body {
            background: linear-gradient(135deg, #56ccf2, #2f80ed);
            font-family: 'Segoe UI', sans-serif;
            height: 100vh;
            display: flex;
            justify-content: center;
            align-items: center;
        }
        .login-card {
            background-color: #fff;
            border-radius: 16px;
            box-shadow: 0 8px 20px rgba(0,0,0,0.15);
            padding: 40px;
            width: 380px;
            animation: fadeIn 0.5s ease;
        }
        .login-card h3 {
            font-weight: 600;
            color: #2f80ed;
        }
        .btn-login {
            background-color: #2f80ed;
            color: white;
            border-radius: 10px;
            font-weight: 500;
        }
        .btn-login:hover {
            background-color: #2567c7;
        }
        .text-small {
            font-size: 14px;
            margin-top: 10px;
        }
        .text-link {
            color: #2f80ed;
            cursor: pointer;
        }
        .text-link:hover {
            text-decoration: underline;
        }
        @keyframes fadeIn {
            from {opacity: 0; transform: translateY(10px);}
            to {opacity: 1; transform: translateY(0);}
        }
    </style>
</head>
<body>

    <div class="login-card">
        <h3 class="text-center mb-4">Family Travel Planner</h3>
        <form action="LoginController" method="post">
            <div class="mb-3">
                <label class="form-label">Tên đăng nhập</label>
                <input type="text" class="form-control" name="username" required autofocus
                       placeholder="Nhập tên tài khoản">
            </div>

            <div class="mb-3">
                <label class="form-label">Mật khẩu</label>
                <input type="password" class="form-control" name="password" required
                       placeholder="Nhập mật khẩu">
            </div>

            <button type="submit" class="btn btn-login w-100">Đăng nhập</button>

            <c:if test="${not empty error}">
                <div class="alert alert-danger mt-3 text-center">${error}</div>
            </c:if>

            <div class="text-center text-small">
                <span>Chưa có tài khoản?</span>
                <span class="text-link" data-bs-toggle="modal" data-bs-target="#registerModal">Đăng ký ngay</span>
            </div>
        </form>
    </div>

    <!-- Modal Đăng ký -->
    <div class="modal fade" id="registerModal" tabindex="-1" aria-labelledby="registerLabel" aria-hidden="true">
      <div class="modal-dialog">
        <div class="modal-content">
          <form action="LoginController" method="post">
            <div class="modal-header">
              <h5 class="modal-title" id="registerLabel">Đăng ký tài khoản mới</h5>
              <button type="button" class="btn-close" data-bs-dismiss="modal" aria-label="Đóng"></button>
            </div>
            <div class="modal-body">
              <input type="hidden" name="action" value="register">

              <div class="mb-3">
                <label class="form-label">Tên đăng nhập</label>
                <input type="text" name="username" class="form-control" required placeholder="Nhập tên tài khoản">
              </div>
              <div class="mb-3">
                <label class="form-label">Mật khẩu</label>
                <input type="password" name="password" class="form-control" required placeholder="Nhập mật khẩu">
              </div>
              <div class="mb-3">
                <label class="form-label">Họ tên</label>
                <input type="text" name="fullname" class="form-control" required placeholder="Nhập họ tên đầy đủ">
              </div>
              <div class="mb-3">
                <label class="form-label">Email</label>
                <input type="email" name="email" class="form-control" required placeholder="Nhập email">
              </div>
              <input type="hidden" name="role" value="member">
            </div>
            <div class="modal-footer">
              <button type="button" class="btn btn-secondary" data-bs-dismiss="modal">Hủy</button>
              <button type="submit" class="btn btn-primary">Đăng ký</button>
            </div>
          </form>
        </div>
      </div>
    </div>

    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>
