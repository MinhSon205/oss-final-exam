<?php
$version = "v1.0";
?>
<!DOCTYPE html>
<html lang="vi">
<head><meta charset="UTF-8"><title>PHP CI/CD</title></head>
<body style="font-family:sans-serif;max-width:600px;margin:40px auto">
  <h1>Xin chào từ PHP!</h1>
  <p>Phiên bản: <b><?php echo $version; ?></b></p>
  <p>PHP <?php echo phpversion(); ?> – deploy tự động bằng GitHub Actions</p>
  <p>Thời gian server: <?php echo date("d/m/Y H:i:s"); ?></p>
</body>
</html>
