package oss;

import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpServer;

import java.io.IOException;
import java.io.OutputStream;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;
import java.sql.*;
import java.util.HashMap;
import java.util.Map;

/** Web app quản lý sản phẩm: Java 17 (HttpServer có sẵn) + MySQL 8 qua JDBC. */
public class App {
    static final String HOST = env("DB_HOST", "db");
    static final String URL = "jdbc:mysql://" + HOST + ":3306/" + env("DB_NAME", "shop")
            + "?useSSL=false&allowPublicKeyRetrieval=true&characterEncoding=UTF-8";
    static final String USER = env("DB_USER", "student");
    static final String PASS = env("DB_PASS", "student123");

    public static void main(String[] args) throws Exception {
        initDb();
        HttpServer server = HttpServer.create(new InetSocketAddress(8080), 0);
        server.createContext("/", App::handle);
        server.start();
        System.out.println("Java app chạy ở cổng 8080");
    }

    static String env(String k, String def) {
        String v = System.getenv(k);
        return v == null || v.isEmpty() ? def : v;
    }

    static Connection connect() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASS);
    }

    /** Thử kết nối lại tối đa 30 lần (mỗi lần 2 giây) chờ MySQL khởi động xong. */
    static void initDb() throws InterruptedException {
        for (int i = 1; i <= 30; i++) {
            try (Connection c = connect(); Statement st = c.createStatement()) {
                st.execute("CREATE TABLE IF NOT EXISTS sanpham ("
                        + "id INT AUTO_INCREMENT PRIMARY KEY, ten VARCHAR(100) NOT NULL, gia INT NOT NULL"
                        + ") DEFAULT CHARSET=utf8mb4");
                System.out.println("Đã kết nối MySQL");
                return;
            } catch (SQLException e) {
                System.out.println("Chờ MySQL (" + i + "/30): " + e.getMessage());
                Thread.sleep(2000);
            }
        }
        System.out.println("Không kết nối được MySQL, trang web sẽ báo lỗi.");
    }

    static void handle(HttpExchange ex) throws IOException {
        try {
            if ("POST".equals(ex.getRequestMethod())) {
                Map<String, String> f = parseForm(new String(ex.getRequestBody().readAllBytes(), StandardCharsets.UTF_8));
                String ten = f.getOrDefault("ten", "").trim();
                if (!ten.isEmpty()) {
                    try (Connection c = connect();
                         PreparedStatement ps = c.prepareStatement("INSERT INTO sanpham (ten, gia) VALUES (?, ?)")) {
                        ps.setString(1, ten);
                        ps.setInt(2, parseIntSafe(f.get("gia")));
                        ps.executeUpdate();
                    }
                }
                ex.getResponseHeaders().add("Location", "./");  // tương đối: chạy được sau gateway /java/
                ex.sendResponseHeaders(303, -1);
                ex.close();
                return;
            }
            send(ex, 200, page());
        } catch (SQLException e) {
            send(ex, 500, "<h1>Lỗi kết nối MySQL</h1><p>" + esc(e.getMessage()) + "</p>");
        }
    }

    static String page() throws SQLException {
        StringBuilder sb = new StringBuilder();
        sb.append("<!DOCTYPE html><html lang='vi'><head><meta charset='UTF-8'><title>Project 3 - Java + MySQL</title></head>")
          .append("<body style='font-family:sans-serif;max-width:700px;margin:30px auto'>")
          .append("<h1>Quản lý sản phẩm</h1>")
          .append("<p>Java ").append(System.getProperty("java.version")).append(" + MySQL – container: ")
          .append(hostname()).append("</p>")
          .append("<form method='post' action=''><input name='ten' placeholder='Tên sản phẩm' required> ")
          .append("<input name='gia' type='number' placeholder='Giá'> <button type='submit'>Thêm</button></form>")
          .append("<table border='1' cellpadding='6' style='border-collapse:collapse;margin-top:15px'>")
          .append("<tr><th>ID</th><th>Tên</th><th>Giá</th></tr>");
        try (Connection c = connect(); Statement st = c.createStatement();
             ResultSet rs = st.executeQuery("SELECT * FROM sanpham ORDER BY id")) {
            while (rs.next()) {
                sb.append("<tr><td>").append(rs.getInt("id")).append("</td><td>")
                  .append(esc(rs.getString("ten"))).append("</td><td>")
                  .append(rs.getInt("gia")).append("</td></tr>");
            }
        }
        return sb.append("</table></body></html>").toString();
    }

    static void send(HttpExchange ex, int code, String html) throws IOException {
        byte[] b = html.getBytes(StandardCharsets.UTF_8);
        ex.getResponseHeaders().add("Content-Type", "text/html; charset=utf-8");
        ex.sendResponseHeaders(code, b.length);
        try (OutputStream os = ex.getResponseBody()) { os.write(b); }
    }

    static Map<String, String> parseForm(String body) {
        Map<String, String> m = new HashMap<>();
        for (String p : body.split("&")) {
            String[] kv = p.split("=", 2);
            if (kv.length == 2) m.put(URLDecoder.decode(kv[0], StandardCharsets.UTF_8), URLDecoder.decode(kv[1], StandardCharsets.UTF_8));
        }
        return m;
    }

    static int parseIntSafe(String s) {
        try { return Integer.parseInt(s.trim()); } catch (Exception e) { return 0; }
    }

    static String hostname() {
        try { return InetAddress.getLocalHost().getHostName(); } catch (Exception e) { return "?"; }
    }

    static String esc(String s) {
        return s == null ? "" : s.replace("&", "&amp;").replace("<", "&lt;").replace(">", "&gt;");
    }
}
