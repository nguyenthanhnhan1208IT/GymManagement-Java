package nguyenthanhnhanGiT2;


	import com.sun.net.httpserver.HttpServer;
	import com.sun.net.httpserver.HttpHandler;
	import com.sun.net.httpserver.HttpExchange;

	import java.io.IOException;
	import java.io.OutputStream;
	import java.net.InetSocketAddress;
	import java.nio.charset.StandardCharsets;
	import java.util.ArrayList;
	import java.util.List;

	public class ShopServer {

	    // Lưu danh sách sản phẩm và giỏ hàng trên bộ nhớ
	    static List<Product> products = new ArrayList<>();
	    static List<Product> cart = new ArrayList<>();

	    public static void main(String[] args) throws IOException {
	        // 1. Tạo dữ liệu sản phẩm mẫu
	        products.add(new Product(1, "Áo Thun Nam Basic", 150000, "https://placehold.co"));
	        products.add(new Product(2, "Quần Jeans Xanh", 350000, "https://placehold.co"));
	        products.add(new Product(3, "Giày Sneaker Trắng", 500000, "https://placehold.co"));

	        // 2. Khởi tạo Web Server tại cổng 8080
	        HttpServer server = HttpServer.create(new InetSocketAddress(8080), 0);

	        // 3. Cấu hình các đường dẫn (Routes)
	        server.createContext("/", new HomeHandler());
	        server.createContext("/add", new AddToCartHandler());
	        server.createContext("/cart", new CartHandler());
	        server.createContext("/clear", new ClearCartHandler());

	        server.setExecutor(null);
	        server.start();
	        System.out.println("=========================================");
	        System.out.println("WEB DA CHAY THANH CONG!");
	        System.out.println("Hay mo trinh duyet: http://localhost:8080");
	        System.out.println("=========================================");
	    }

	    // Xử lý trang chủ
	    static class HomeHandler implements HttpHandler {
	        @Override
	        public void handle(HttpExchange exchange) throws IOException {
	            StringBuilder html = new StringBuilder();
	            html.append("<!DOCTYPE html><html><head><meta charset='UTF-8'><title>Shop Java Thuần</title>");
	            html.append("<link href='https://jsdelivr.net' rel='stylesheet'></head>");
	            html.append("<body class='container mt-4'>");
	            html.append("<div class='d-flex justify-content-between align-items-center mb-4'>");
	            html.append("<h2>Cửa Hàng Java</h2>");
	            html.append("<a href='/cart' class='btn btn-warning'>Giỏ Hàng (").append(cart.size()).append(")</a>");
	            html.append("</div><div class='row'>");

	            for (Product p : products) {
	                html.append("<div class='col-md-4 mb-3'><div class='card shadow-sm'>");
	                html.append("<img src='").append(p.imageUrl).append("' class='card-img-top'>");
	                html.append("<div class='card-body'>");
	                html.append("<h5 class='card-title'>").append(p.name).append("</h5>");
	                html.append("<p class='text-danger fw-bold'>").append(String.format("%,.0f", p.price)).append(" VNĐ</p>");
	                html.append("<a href='/add?id=").append(p.id).append("' class='btn btn-primary w-100'>Thêm vào giỏ</a>");
	                html.append("</div></div></div>");
	            }

	            html.append("</div></body></html>");
	            sendResponse(exchange, html.toString());
	        }
	    }

	    // Xử lý thêm vào giỏ hàng
	    static class AddToCartHandler implements HttpHandler {
	        @Override
	        public void handle(HttpExchange exchange) throws IOException {
	            String query = exchange.getRequestURI().getQuery(); // Lấy phần id=1
	            if (query != null && query.startsWith("id=")) {
	                int id = Integer.parseInt(query.split("=")[1]);
	                for (Product p : products) {
	                    if (p.id == id) {
	                        cart.add(p);
	                        break;
	                    }
	                }
	            }
	            // Chuyển hướng về trang chủ
	            exchange.getResponseHeaders().set("Location", "/");
	            exchange.sendResponseHeaders(302, -1);
	        }
	    }

	    // Xử lý trang giỏ hàng
	    static class CartHandler implements HttpHandler {
	        @Override
	        public void handle(HttpExchange exchange) throws IOException {
	            double total = 0;
	            StringBuilder html = new StringBuilder();
	            html.append("<!DOCTYPE html><html><head><meta charset='UTF-8'><title>Giỏ Hàng</title>");
	            html.append("<link href='https://jsdelivr.net' rel='stylesheet'></head>");
	            html.append("<body class='container mt-4'><h2>Giỏ Hàng Của Bạn</h2>");
	            html.append("<table class='table table-bordered mt-3'><thead><tr><th>Tên Sản Phẩm</th><th>Giá</th></tr></thead><tbody>");

	            for (Product item : cart) {
	                html.append("<tr><td>").append(item.name).append("</td>");
	                html.append("<td>").append(String.format("%,.0f", item.price)).append(" VNĐ</td></tr>");
	                total += item.price;
	            }

	            html.append("</tbody></table>");
	            html.append("<h4 class='text-end text-danger'>Tổng cộng: ").append(String.format("%,.0f", total)).append(" VNĐ</h4>");
	            html.append("<a href='/' class='btn btn-secondary'>Tiếp tục mua hàng</a> ");
	            html.append("<a href='/clear' class='btn btn-danger'>Xóa giỏ hàng</a></body></html>");
	            sendResponse(exchange, html.toString());
	        }
	    }

	    // Xử lý xóa giỏ hàng
	    static class ClearCartHandler implements HttpHandler {
	        @Override
	        public void handle(HttpExchange exchange) throws IOException {
	            cart.clear();
	            exchange.getResponseHeaders().set("Location", "/cart");
	            exchange.sendResponseHeaders(302, -1);
	        }
	    }

	    // Hàm gửi dữ liệu HTML về trình duyệt
	    private static void sendResponse(HttpExchange exchange, String response) throws IOException {
	        byte[] bytes = response.getBytes(StandardCharsets.UTF_8);
	        exchange.getResponseHeaders().set("Content-Type", "text/html; charset=UTF-8");
	        exchange.sendResponseHeaders(200, bytes.length);
	        try (OutputStream os = exchange.getResponseBody()) {
	            os.write(bytes);
	        }
	    }

	    // Lớp đối tượng Sản phẩm
	    static class Product {
	        int id;
	        String name;
	        double price;
	        String imageUrl;

	        Product(int id, String name, double price, String imageUrl) {
	            this.id = id;
	            this.name = name;
	            this.price = price;
	            this.imageUrl = imageUrl;
	        }
	    }
	}


