package nguyenthanhnhanGiT2;

import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpServer;
import java.io.*;
import java.net.InetSocketAddress;
import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.util.*;

public class EmployeeWebApp {

    static class Employee {
        String id, name, dept, pos;
        long salary;
        Employee(String id, String name, String dept, String pos, long salary) {
            this.id = id; this.name = name; this.dept = dept; this.pos = pos; this.salary = salary;
        }
    }

    private static final List<Employee> list = new ArrayList<>();
    private static final String CSV_FILE = "danh_sach_nhan_vien.csv";

    public static void main(String[] args) throws IOException {
        loadCsv();
        if (list.isEmpty()) {
            list.add(new Employee("NV001", "Nguyen Minh Anh", "Ky thuat", "Lap trinh vien", 18000000));
            list.add(new Employee("NV002", "Tran Thu Ha", "Nhan su", "Chuyen vien HR", 14000000));
            saveCsv();
        }
        HttpServer server = HttpServer.create(new InetSocketAddress(8081), 0);
        server.createContext("/", EmployeeWebApp::home);
        server.createContext("/add", EmployeeWebApp::add);
        server.createContext("/del", EmployeeWebApp::del);
        server.createContext("/export", EmployeeWebApp::exportCsv);
        server.createContext("/import", EmployeeWebApp::importCsv);
        server.start();
        System.out.println("CHAY THANH CONG! Mo trinh duyet: http://localhost:8081");
    }

    private static void home(HttpExchange ex) throws IOException {
        String q = ex.getRequestURI().getQuery();
        String kw = (q != null && q.startsWith("q=")) ? URLDecoder.decode(q.substring(2), "UTF-8").toLowerCase().trim() : "";
        StringBuilder rows = new StringBuilder();
        for (int i = 0; i < list.size(); i++) {
            Employee e = list.get(i);
            String txt = (e.id + " " + e.name + " " + e.dept + " " + e.pos).toLowerCase();
            if (!kw.isEmpty() && !txt.contains(kw)) continue;
            rows.append("<tr><td>").append(esc(e.id)).append("</td><td>").append(esc(e.name))
                .append("</td><td>").append(esc(e.dept)).append("</td><td>").append(esc(e.pos))
                .append("</td><td>").append(String.format("%,d", e.salary))
                .append("</td><td><a class='del' href='/del?i=").append(i).append("'>Xoa</a></td></tr>");
        }
        String html = "<!DOCTYPE html><html><head><meta charset='UTF-8'><title>QL Nhan Vien</title>"
            + "<style>body{font-family:Arial;background:#f4f6f9;margin:20px}.box{max-width:980px;margin:auto;background:#fff;padding:20px;border-radius:8px}"
            + ".bar{display:flex;gap:8px;margin-bottom:12px;flex-wrap:wrap}input,button{padding:8px;border:1px solid #ccc;border-radius:4px}"
            + "button,.btn{background:#2563eb;color:#fff;border:none;padding:8px 12px;border-radius:4px;text-decoration:none;cursor:pointer}"
            + ".green{background:#16a34a}.del{background:#dc2626;color:#fff;padding:4px 8px;border-radius:4px;text-decoration:none}"
            + "table{width:100%;border-collapse:collapse;margin-top:12px}th,td{border:1px solid #ddd;padding:8px;text-align:left}th{background:#f1f5f9}</style></head><body>"
            + "<div class='box'><h2>Quan Ly Nhan Vien (Java & Excel)</h2>"
            + "<div class='bar'><form method='GET' action='/' style='display:flex;gap:6px;flex:1'>"
            + "<input name='q' value='" + esc(kw) + "' placeholder='Tim ma, ten, phong ban...' style='flex:1'><button>Tim</button></form>"
            + "<a class='btn green' href='/export'>Xuat Excel (.csv)</a></div>"
            + "<form method='POST' action='/import' enctype='multipart/form-data' class='bar'>"
            + "<input type='file' name='file' accept='.csv' required><button>Nhap Excel (.csv)</button></form>"
            + "<form method='POST' action='/add' class='bar'>"
            + "<input name='id' placeholder='Ma NV' required><input name='name' placeholder='Ho ten' required>"
            + "<input name='dept' placeholder='Phong ban'><input name='pos' placeholder='Chuc vu'>"
            + "<input type='number' name='salary' placeholder='Luong' value='0'><button>+ Them</button></form>"
            + "<table><thead><tr><th>Ma NV</th><th>Ho ten</th><th>Phong ban</th><th>Chuc vu</th><th>Luong</th><th>Xoa</th></tr></thead>"
            + "<tbody>" + rows + "</tbody></table></div></body></html>";
        byte[] b = html.getBytes(StandardCharsets.UTF_8);
        ex.getResponseHeaders().set("Content-Type", "text/html; charset=UTF-8");
        ex.sendResponseHeaders(200, b.length);
        try (OutputStream os = ex.getResponseBody()) { os.write(b); }
    }

    private static void add(HttpExchange ex) throws IOException {
        if ("POST".equalsIgnoreCase(ex.getRequestMethod())) {
            String body = new String(ex.getRequestBody().readAllBytes(), StandardCharsets.UTF_8);
            Map<String, String> p = new HashMap<>();
            for (String pair : body.split("&")) {
                String[] kv = pair.split("=", 2);
                if (kv.length == 2) p.put(URLDecoder.decode(kv[0], "UTF-8"), URLDecoder.decode(kv[1], "UTF-8"));
            }
            long sal = 0;
            try { sal = Long.parseLong(p.getOrDefault("salary", "0").trim()); } catch (Exception ignored) {}
            if (!p.getOrDefault("id", "").isEmpty() && !p.getOrDefault("name", "").isEmpty()) {
                list.add(new Employee(p.get("id").trim(), p.get("name").trim(), p.getOrDefault("dept", "").trim(), p.getOrDefault("pos", "").trim(), sal));
                saveCsv();
            }
        }
        redirect(ex);
    }

    private static void del(HttpExchange ex) throws IOException {
        String q = ex.getRequestURI().getQuery();
        if (q != null && q.startsWith("i=")) {
            try {
                int idx = Integer.parseInt(q.substring(2));
                if (idx >= 0 && idx < list.size()) { list.remove(idx); saveCsv(); }
            } catch (Exception ignored) {}
        }
        redirect(ex);
    }

    private static void exportCsv(HttpExchange ex) throws IOException {
        saveCsv();
        byte[] data = Files.readAllBytes(Paths.get(CSV_FILE));
        ex.getResponseHeaders().set("Content-Type", "text/csv; charset=UTF-8");
        ex.getResponseHeaders().set("Content-Disposition", "attachment; filename=\"danh_sach_nhan_vien.csv\"");
        ex.sendResponseHeaders(200, data.length);
        try (OutputStream os = ex.getResponseBody()) { os.write(data); }
    }

    private static void importCsv(HttpExchange ex) throws IOException {
        if ("POST".equalsIgnoreCase(ex.getRequestMethod())) {
            String raw = new String(ex.getRequestBody().readAllBytes(), StandardCharsets.UTF_8);
            int s = raw.indexOf("\r\n\r\n");
            if (s != -1) {
                String c = raw.substring(s + 4);
                int e = c.lastIndexOf("\r\n------");
                if (e != -1) c = c.substring(0, e);
                List<Employee> imp = parseCsv(c.replace("\uFEFF", ""));
                if (!imp.isEmpty()) { list.clear(); list.addAll(imp); saveCsv(); }
            }
        }
        redirect(ex);
    }

    private static void saveCsv() {
        StringBuilder sb = new StringBuilder("\uFEFFMa NV,Ho ten,Phong ban,Chuc vu,Luong\n");
        for (Employee e : list) {
            sb.append(e.id.replace(",", " ")).append(",").append(e.name.replace(",", " ")).append(",")
              .append(e.dept.replace(",", " ")).append(",").append(e.pos.replace(",", " ")).append(",").append(e.salary).append("\n");
        }
        try { Files.write(Paths.get(CSV_FILE), sb.toString().getBytes(StandardCharsets.UTF_8)); } catch (IOException ignored) {}
    }

    private static void loadCsv() {
        Path p = Paths.get(CSV_FILE);
        if (!Files.exists(p)) return;
        try {
            String c = new String(Files.readAllBytes(p), StandardCharsets.UTF_8).replace("\uFEFF", "");
            list.clear(); list.addAll(parseCsv(c));
        } catch (IOException ignored) {}
    }

    private static List<Employee> parseCsv(String c) {
        List<Employee> res = new ArrayList<>();
        String[] lines = c.split("\r?\n");
        for (int i = 1; i < lines.length; i++) {
            String[] col = lines[i].split(",", -1);
            if (col.length >= 2 && !col[0].trim().isEmpty()) {
                long sal = 0;
                try { if (col.length > 4) sal = Long.parseLong(col[4].trim().replaceAll("[^0-9]", "")); } catch (Exception ignored) {}
                res.add(new Employee(col[0].trim(), col[1].trim(), col.length > 2 ? col[2].trim() : "", col.length > 3 ? col[3].trim() : "", sal));
            }
        }
        return res;
    }

    private static String esc(String s) {
        return s == null ? "" : s.replace("&", "&amp;").replace("<", "&lt;").replace(">", "&gt;").replace("'", "&#39;");
    }

    private static void redirect(HttpExchange ex) throws IOException {
        ex.getResponseHeaders().set("Location", "/");
        ex.sendResponseHeaders(302, -1);
        ex.close();
    }
}
