<?php
$host = getenv('DB_HOST') ?: 'db';
$user = getenv('DB_USER') ?: 'student';
$pass = getenv('DB_PASS') ?: 'student123';
$name = getenv('DB_NAME') ?: 'qlsv';

$conn = @new mysqli($host, $user, $pass, $name);
$error = $conn->connect_error;

if (!$error) {
    $conn->set_charset('utf8mb4');
    if ($_SERVER['REQUEST_METHOD'] === 'POST' && !empty($_POST['mssv']) && !empty($_POST['hoten'])) {
        $stmt = $conn->prepare('INSERT INTO sinhvien (mssv, hoten, lop) VALUES (?, ?, ?)');
        $stmt->bind_param('sss', $_POST['mssv'], $_POST['hoten'], $_POST['lop']);
        $stmt->execute();
        header('Location: ./');   // đường dẫn tương đối: chạy được cả sau gateway /php/
        exit;
    }
    $rows = $conn->query('SELECT * FROM sinhvien ORDER BY id');
}
?>
<!DOCTYPE html>
<html lang="vi">
<head><meta charset="UTF-8"><title>Project 1 - PHP 5 + MySQL</title></head>
<body style="font-family:sans-serif;max-width:700px;margin:30px auto">
  <h1>Quản lý sinh viên</h1>
  <p>PHP <?php echo phpversion(); ?> + Apache + MySQL
     <?php if (!$error) echo $conn->server_info; ?> – container: <?php echo gethostname(); ?></p>

  <?php if ($error): ?>
    <p style="color:red">Chưa kết nối được MySQL (<?php echo htmlspecialchars($error); ?>).
       MySQL đang khởi động, đợi 20–40 giây rồi F5.</p>
  <?php else: ?>
    <form method="post" action="">
      <input name="mssv" placeholder="MSSV" required>
      <input name="hoten" placeholder="Họ tên" required>
      <input name="lop" placeholder="Lớp">
      <button type="submit">Thêm</button>
    </form>
    <table border="1" cellpadding="6" style="border-collapse:collapse;margin-top:15px">
      <tr><th>ID</th><th>MSSV</th><th>Họ tên</th><th>Lớp</th></tr>
      <?php while ($r = $rows->fetch_assoc()): ?>
        <tr>
          <td><?php echo $r['id']; ?></td>
          <td><?php echo htmlspecialchars($r['mssv']); ?></td>
          <td><?php echo htmlspecialchars($r['hoten']); ?></td>
          <td><?php echo htmlspecialchars($r['lop']); ?></td>
        </tr>
      <?php endwhile; ?>
    </table>
  <?php endif; ?>
</body>
</html>
