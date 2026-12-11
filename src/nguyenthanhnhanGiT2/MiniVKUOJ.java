package nguyenthanhnhanGiT2;

import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpServer;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.InetSocketAddress;
import java.net.URLDecoder;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;

public class MiniVKUOJ {

    static class Problem {
        String id, title, group, description, sampleIn, sampleOut, testIn, testOut;
        int points;

        Problem(String id, String title, String group, int points, String desc,
                String sIn, String sOut, String tIn, String tOut) {
            this.id = id;
            this.title = title;
            this.group = group;
            this.points = points;
            this.description = desc;
            this.sampleIn = sIn;
            this.sampleOut = sOut;
            this.testIn = tIn;
            this.testOut = tOut;
        }
    }

    static class Submission {
        int subId;
        String time, problemId, lang, status, detail;

        Submission(int subId, String time, String problemId, String lang, String status, String detail) {
            this.subId = subId;
            this.time = time;
            this.problemId = problemId;
            this.lang = lang;
            this.status = status;
            this.detail = detail;
        }
    }

    static class JudgeResult {
        String status, output;

        JudgeResult(String status, String output) {
            this.status = status;
            this.output = output;
        }
    }

    static List<Problem> problems = new ArrayList<>();
    static List<Submission> submissions = new ArrayList<>();

    public static void main(String[] args) throws IOException {
        initSampleProblems();

        HttpServer server = HttpServer.create(new InetSocketAddress(8083), 0);
        server.createContext("/", MiniVKUOJ::handleHome);
        server.createContext("/problem", MiniVKUOJ::handleProblem);
        server.createContext("/submit", MiniVKUOJ::handleSubmit);
        server.createContext("/submissions", MiniVKUOJ::handleSubmissions);
        server.setExecutor(null);
        server.start();

        System.out.println("Server VKUOJ Mini da san sang tai: http://localhost:8083");
    }

    static void initSampleProblems() {
        problems.add(new Problem(
                "aplusb",
                "Tổng hai số nguyên",
                "Cơ bản",
                10,
                "Cho hai số nguyên A và B. Hãy tính và in ra tổng A + B.",
                "3 5",
                "8",
                "125 375",
                "500"
        ));

        problems.add(new Problem(
                "playlist",
                "Quản lý danh sách phát (Playlist)",
                "Mảng 1 chiều",
                20,
                "Quản lý N bài hát và thực hiện Q thao tác: 1 pos id (chèn), 2 pos id (sửa), 3 pos (xóa). In ra số bài còn lại và danh sách mã bài hát (hoặc EMPTY).",
                "4 5\n101 102 103 104\n1 2 999\n2 4 555\n3 1\n1 5 888\n3 3",
                "4\n999 102 104 888",
                "2 3\n10 20\n2 1 30\n3 2\n3 1",
                "0\nEMPTY"
        ));
    }

    static void handleHome(HttpExchange exchange) throws IOException {
        String thStyle = "padding:12px;border-bottom:2px solid #e0e0e0;background:#f8f9fa;text-align:left;";
        String tdStyle = "padding:12px;border-bottom:1px solid #e0e0e0;";
        String btnStyle = "background:#1a237e;color:#fff;padding:7px 14px;border-radius:4px;text-decoration:none;font-size:14px;display:inline-block;";

        StringBuilder rows = new StringBuilder();
        for (Problem p : problems) {
            rows.append("<tr>")
                .append("<td style='").append(tdStyle).append("'><a href='/problem?id=").append(p.id).append("' style='color:#1a237e;text-decoration:none;font-weight:bold;'>").append(p.title).append("</a></td>")
                .append("<td style='").append(tdStyle).append("'><code>").append(p.id).append("</code></td>")
                .append("<td style='").append(tdStyle).append("'>").append(p.group).append("</td>")
                .append("<td style='").append(tdStyle).append("'>").append(p.points).append("p</td>")
                .append("<td style='").append(tdStyle).append("'><a style='").append(btnStyle).append("' href='/problem?id=").append(p.id).append("'>Làm bài</a></td>")
                .append("</tr>");
        }

        String html = layout("Danh sách bài tập - VKUOJ Mini",
                "<h2 style='margin-top:0;color:#1a237e;'>Danh sách bài tập</h2>" +
                "<table style='width:100%;border-collapse:collapse;'>" +
                "<thead><tr>" +
                "<th style='" + thStyle + "'>Tên bài</th>" +
                "<th style='" + thStyle + "'>Mã bài</th>" +
                "<th style='" + thStyle + "'>Nhóm bài</th>" +
                "<th style='" + thStyle + "'>Điểm</th>" +
                "<th style='" + thStyle + "'>Thao tác</th>" +
                "</tr></thead>" +
                "<tbody>" + rows + "</tbody></table>");
        sendHtml(exchange, html);
    }

    static void handleProblem(HttpExchange exchange) throws IOException {
        String query = exchange.getRequestURI().getQuery();
        String id = (query != null && query.startsWith("id=")) ? query.substring(3) : "";
        Problem p = null;
        for (Problem item : problems) {
            if (item.id.equals(id)) {
                p = item;
                break;
            }
        }

        if (p == null) {
            sendHtml(exchange, layout("Lỗi", "<h3>Không tìm thấy bài tập!</h3>"));
            return;
        }

        String preStyle = "background:#272822;color:#f8f8f2;padding:12px;border-radius:5px;overflow-x:auto;font-family:Consolas,monospace;";
        String btnStyle = "background:#1a237e;color:#fff;padding:10px 20px;border:none;border-radius:4px;cursor:pointer;font-size:15px;font-weight:bold;";

        String content = "<h2 style='margin-top:0;color:#1a237e;'>" + p.title +
                " <span style='background:#e8eaf6;color:#1a237e;padding:4px 10px;border-radius:12px;font-size:14px;'>" + p.points + " điểm</span></h2>" +
                "<p style='line-height:1.6;'>" + p.description + "</p>" +
                "<div style='display:grid;grid-template-columns:1fr 1fr;gap:15px;margin:20px 0;'>" +
                "  <div><h4 style='margin:0 0 8px 0;'>Sample Input</h4><pre style='" + preStyle + "'>" + escapeHtml(p.sampleIn) + "</pre></div>" +
                "  <div><h4 style='margin:0 0 8px 0;'>Sample Output</h4><pre style='" + preStyle + "'>" + escapeHtml(p.sampleOut) + "</pre></div>" +
                "</div>" +
                "<hr style='border:0;border-top:1px solid #eee;margin:20px 0;'>" +
                "<h3>Nộp bài giải</h3>" +
                "<form method='POST' action='/submit'>" +
                "  <input type='hidden' name='problemId' value='" + p.id + "'>" +
                "  <label style='font-weight:bold;'>Chọn ngôn ngữ: </label>" +
                "  <select name='lang' style='padding:6px 10px;border-radius:4px;border:1px solid #ccc;'>" +
                "    <option value='java'>Java (Tên class bắt buộc là Main)</option>" +
                "    <option value='cpp'>C++ (Yêu cầu máy có cài g++)</option>" +
                "    <option value='python'>Python 3 (Yêu cầu máy có cài Python)</option>" +
                "  </select><br><br>" +
                "  <textarea name='code' rows='14' style='width:100%;font-family:Consolas,monospace;font-size:14px;padding:12px;border:1px solid #ccc;border-radius:5px;box-sizing:border-box;' placeholder='Dán mã nguồn của bạn vào đây...' required></textarea><br><br>" +
                "  <button type='submit' style='" + btnStyle + "'>Nộp bài & Chấm tự động</button>" +
                "</form>";

        sendHtml(exchange, layout(p.title + " - VKUOJ Mini", content));
    }

    static void handleSubmit(HttpExchange exchange) throws IOException {
        if (!"POST".equalsIgnoreCase(exchange.getRequestMethod())) {
            exchange.getResponseHeaders().add("Location", "/");
            exchange.sendResponseHeaders(302, -1);
            return;
        }

        String body = readAll(exchange.getRequestBody());
        Map<String, String> params = parseForm(body);
        String problemId = params.get("problemId");
        String lang = params.get("lang");
        String code = params.get("code");

        Problem p = null;
        for (Problem item : problems) {
            if (item.id.equals(problemId)) {
                p = item;
                break;
            }
        }
        if (p == null) return;

        JudgeResult result = executeCodeLocal(lang, code, p.testIn);
        String status = result.status;
        String actualOutput = result.output;

        if ("OK".equals(status)) {
            if (normalize(actualOutput).equals(normalize(p.testOut))) {
                status = "AC (Accepted)";
            } else {
                status = "WA (Wrong Answer)";
            }
        }

        String time = LocalTime.now().format(DateTimeFormatter.ofPattern("HH:mm:ss"));
        submissions.add(0, new Submission(submissions.size() + 1, time, p.id, lang.toUpperCase(), status, actualOutput));

        exchange.getResponseHeaders().add("Location", "/submissions");
        exchange.sendResponseHeaders(302, -1);
    }
    static void handleSubmissions(HttpExchange exchange) throws IOException {
        String thStyle = "padding:12px;border-bottom:2px solid #e0e0e0;background:#f8f9fa;text-align:left;";
        String tdStyle = "padding:12px;border-bottom:1px solid #e0e0e0;";
        String preStyle = "background:#272822;color:#f8f8f2;padding:8px;border-radius:4px;margin:0;max-height:75px;overflow:auto;font-family:Consolas,monospace;font-size:13px;";

        StringBuilder rows = new StringBuilder();
        for (Submission s : submissions) {
            String color = s.status.startsWith("AC") ? "#2e7d32" : "#c62828";
            rows.append("<tr>")
                .append("<td style='").append(tdStyle).append("'>#").append(s.subId).append("</td>")
                .append("<td style='").append(tdStyle).append("'>").append(s.time).append("</td>")
                .append("<td style='").append(tdStyle).append("'><code>").append(s.problemId).append("</code></td>")
                .append("<td style='").append(tdStyle).append("'>").append(s.lang).append("</td>")
                .append("<td style='").append(tdStyle).append("color:").append(color).append(";font-weight:bold;'>").append(s.status).append("</td>")
                .append("<td style='").append(tdStyle).append("'><pre style='").append(preStyle).append("'>").append(escapeHtml(s.detail)).append("</pre></td>")
                .append("</tr>");
        }

        String emptyRow = "<tr><td colspan='6' style='text-align:center;padding:20px;color:#666;'>Chưa có bài nộp nào.</td></tr>";

        String html = layout("Danh sách bài nộp - VKUOJ Mini",
                "<h2 style='margin-top:0;color:#1a237e;'>Danh sách bài nộp</h2>" +
                "<table style='width:100%;border-collapse:collapse;'>" +
                "<thead><tr>" +
                "<th style='" + thStyle + "'>ID</th>" +
                "<th style='" + thStyle + "'>Thời gian</th>" +
                "<th style='" + thStyle + "'>Bài tập</th>" +
                "<th style='" + thStyle + "'>Ngôn ngữ</th>" +
                "<th style='" + thStyle + "'>Trạng thái</th>" +
                "<th style='" + thStyle + "'>Chi tiết</th>" +
                "</tr></thead>" +
                "<tbody>" + (submissions.isEmpty() ? emptyRow : rows.toString()) + "</tbody></table>");

        sendHtml(exchange, html);
    }

    static String layout(String title, String content) {
        return "<!DOCTYPE html>" +
               "<html lang='vi'>" +
               "<head>" +
               "<meta charset='UTF-8'>" +
               "<title>" + title + "</title>" +
               "<style>" +
               "body{font-family:Segoe UI,Arial,sans-serif;margin:0;background:#f4f6f9;color:#333;}" +
               ".navbar{background:#1a237e;color:#fff;padding:14px 30px;display:flex;gap:20px;align-items:center;}" +
               ".navbar a{color:#fff;text-decoration:none;font-weight:500;}" +
               ".container{max-width:960px;margin:25px auto;background:#fff;padding:25px;border-radius:8px;box-shadow:0 2px 6px rgba(0,0,0,0.08);}" +
               "</style>" +
               "</head>" +
               "<body>" +
               "<div class='navbar'>" +
               "  <strong style='font-size:18px;'>VKUOJ Mini</strong>" +
               "  <a href='/'>Bài tập</a>" +
               "  <a href='/submissions'>Bài nộp</a>" +
               "</div>" +
               "<div class='container'>" + content + "</div>" +
               "</body>" +
               "</html>";
    }

    static void sendHtml(HttpExchange exchange, String html) throws IOException {
        byte[] bytes = html.getBytes("UTF-8");
        exchange.getResponseHeaders().set("Content-Type", "text/html; charset=UTF-8");
        exchange.sendResponseHeaders(200, bytes.length);
        try (OutputStream os = exchange.getResponseBody()) {
            os.write(bytes);
        }
    }

    static String escapeHtml(String text) {
        if (text == null) return "";
        return text.replace("&", "&amp;")
                   .replace("<", "&lt;")
                   .replace(">", "&gt;")
                   .replace("\"", "&quot;");
    }
}