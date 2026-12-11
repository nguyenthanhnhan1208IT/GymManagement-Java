package nguyenthanhnhanGiT2;

import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpHandler;
import com.sun.net.httpserver.HttpServer;

import java.io.IOException;
import java.io.OutputStream;
import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

public class SimpleShop {

    static class Product {
        int id;
        String name;
        String category;
        double price;
        String imageUrl;

        Product(int id, String name, String category, double price, String imageUrl) {
            this.id = id;
            this.name = name;
            this.category = category;
            this.price = price;
            this.imageUrl = imageUrl;
        }
    }

    static List<Product> products = new ArrayList<>();
    static List<Product> cart = new ArrayList<>();

    // ================= ĐÂY LÀ HÀM MAIN =================
    public static void main(String[] args) throws IOException {
        products.add(new Product(1, "Laptop Gaming ASUS ROG", "Laptop", 24990000, "https://unsplash.com"));
        products.add(new Product(2, "Chuột Gaming Logitech G502", "Phụ kiện", 1150000, "https://unsplash.com"));
        products.add(new Product(3, "Bàn phím cơ Keychron K2", "Phụ kiện", 1890000, "https://unsplash.com"));
        products.add(new Product(4, "Tai nghe Sony WH-1000XM5", "Âm thanh", 6490000, "https://unsplash.com"));
        products.add(new Product(5, "Màn hình LG UltraGear 27\"", "Màn hình", 7200000, "https://unsplash.com"));
        products.add(new Product(6, "Loa Bluetooth Marshall", "Âm thanh", 4500000, "https://unsplash.com"));

        // Truyền số 0 để Java tự động tìm cổng trống trên máy
        HttpServer server = HttpServer.create(new InetSocketAddress(0), 0);
        int port = server.getAddress().getPort();

        server.createContext("/", new HomeHandler());
        server.createContext("/shop", new ShopHandler());
        server.createContext("/cart", new CartHandler());
        server.createContext("/add", new AddToCartHandler());
        server.createContext("/remove", new RemoveFromCartHandler());
        server.createContext("/checkout", new CheckoutHandler());

        server.setExecutor(null);
        server.start();
        System.out.println("Website đã khởi động thành công!");
        System.out.println("Hãy bấm vào link sau để mở web: http://localhost:" + port);
    }
    // ===================================================

    static class HomeHandler implements HttpHandler {
        @Override
        public void handle(HttpExchange exchange) throws IOException {
            if (!exchange.getRequestURI().getPath().equals("/")) {
                sendResponse(exchange, "<h1>404 - Không tìm thấy trang</h1>");
                return;
            }

            StringBuilder html = new StringBuilder();
            html.append(getHeader("Trang Chủ - TechStore"));

            html.append("<div class='hero'>")
                .append("<h1>Công Nghệ Đỉnh Cao - Giá Tốt Mỗi Ngày</h1>")
                .append("<p>Khám phá bộ sưu tập Laptop, Gear và Phụ kiện chính hãng mới nhất 2026.</p>")
                .append("<a href='/shop' class='btn btn-primary btn-lg'>Khám Phá Cửa Hàng Ngay &rarr;</a>")
                .append("</div>");

            html.append("<div class='container'>")
                .append("<div class='features'>")
                .append("<div class='feature-box'><h3>🚀 Giao Hàng Nhanh</h3><p>Miễn phí vận chuyển toàn quốc trong 24h.</p></div>")
                .append("<div class='feature-box'><h3>🛡️ Bảo Hành Chính Hãng</h3><p>Lỗi 1 đổi 1 trong 30 ngày đầu sử dụng.</p></div>")
                .append("<div class='feature-box'><h3>💳 Thanh Toán An Toàn</h3><p>Hỗ trợ COD, chuyển khoản và trả góp 0%.</p></div>")
                .append("</div>");

            html.append("<h2 class='section-title'>Sản Phẩm Nổi Bật</h2>")
                .append("<div class='product-grid'>");
            for (int i = 0; i < 3 && i < products.size(); i++) {
                html.append(renderProductCard(products.get(i)));
            }
            html.append("</div>")
                .append("<div style='text-align:center; margin-top: 30px;'>")
                .append("<a href='/shop' class='btn btn-outline'>Xem tất cả sản phẩm &rarr;</a>")
                .append("</div>")
                .append("</div>");

            html.append(getFooter());
            sendResponse(exchange, html.toString());
        }
    }

    static class ShopHandler implements HttpHandler {
        @Override
        public void handle(HttpExchange exchange) throws IOException {
            StringBuilder html = new StringBuilder();
            html.append(getHeader("Cửa Hàng - TechStore"));

            html.append("<div class='container'>")
                .append("<div class='shop-header'>")
                .append("<h2>Tất Cả Sản Phẩm</h2>")
                .append("<p>Chọn những thiết bị công nghệ phù hợp nhất với nhu cầu của bạn</p>")
                .append("</div>")
                .append("<div class='product-grid'>");

            for (Product p : products) {
                html.append(renderProductCard(p));
            }

            html.append("</div></div>");
            html.append(getFooter());
            sendResponse(exchange, html.toString());
        }
    }

    static class CartHandler implements HttpHandler {
        @Override
        public void handle(HttpExchange exchange) throws IOException {
            StringBuilder html = new StringBuilder();
            html.append(getHeader("Giỏ Hàng - TechStore"));

            html.append("<div class='container'>")
                .append("<h2 class='section-title'>Giỏ Hàng Của Bạn</h2>");

            if (cart.isEmpty()) {
                html.append("<div class='empty-cart'>")
                    .append("<p>Giỏ hàng của bạn hiện đang trống!</p>")
                    .append("<a href='/shop' class='btn btn-primary'>Quay lại mua sắm</a>")
                    .append("</div>");
            } else {
                double total = 0;
                html.append("<div class='cart-box'>")
                    .append("<table><thead><tr><th>Sản phẩm</th><th>Danh mục</th><th>Đơn giá</th><th>Thao tác</th></tr></thead><tbody>");

                for (int i = 0; i < cart.size(); i++) {
                    Product p = cart.get(i);
                    html.append("<tr>")
                        .append("<td><strong>").append(p.name).append("</strong></td>")
                        .append("<td><span class='badge'>").append(p.category).append("</span></td>")
                        .append("<td class='price-text'>").append(String.format("%,.0f", p.price)).append(" đ</td>")
                        .append("<td><a href='/remove?index=").append(i).append("' class='btn btn-danger btn-sm'>Xóa</a></td>")
                        .append("</tr>");
                    total += p.price;
                }

                html.append("</tbody></table>")
                    .append("<div class='cart-summary'>")
                    .append("<h3>Tổng thanh toán: <span class='total-price'>").append(String.format("%,.0f", total)).append(" VNĐ</span></h3>")
                    .append("<form action='/checkout' method='get' class='checkout-form'>")
                    .append("<input type='text' placeholder='Họ và tên người nhận' required>")
                    .append("<input type='text' placeholder='Số điện thoại liên hệ' required>")
                    .append("<input type='text' placeholder='Địa chỉ giao hàng chi tiết' required>")
                    .append("<button type='submit' class='btn btn-success btn-lg'>Xác Nhận Đặt Hàng</button>")
                    .append("</form>")
                    .append("</div></div>");
            }

            html.append("</div>");
            html.append(getFooter());
            sendResponse(exchange, html.toString());
        }
    }

    static class AddToCartHandler implements HttpHandler {
        @Override
        public void handle(HttpExchange exchange) throws IOException {
            String query = exchange.getRequestURI().getQuery();
            if (query != null && query.startsWith("id=")) {
                try {
                    int id = Integer.parseInt(query.split("=")[1]);
                    for (Product p : products) {
                        if (p.id == id) {
                            cart.add(p);
                            break;
                        }
                    }
                } catch (NumberFormatException ignored) {}
            }
            String referer = exchange.getRequestHeaders().getFirst("Referer");
            redirect(exchange, (referer != null && referer.contains("/shop")) ? "/shop" : "/cart");
        }
    }

    static class RemoveFromCartHandler implements HttpHandler {
        @Override
        public void handle(HttpExchange exchange) throws IOException {
            String query = exchange.getRequestURI().getQuery();
            if (query != null && query.startsWith("index=")) {
                try {
                    int index = Integer.parseInt(query.split("=")[1]);
                    if (index >= 0 && index < cart.size()) {
                        cart.remove(index);
                    }
                } catch (NumberFormatException ignored) {}
            }
            redirect(exchange, "/cart");
        }
    }

    static class CheckoutHandler implements HttpHandler {
        @Override
        public void handle(HttpExchange exchange) throws IOException {
            cart.clear();
            StringBuilder html = new StringBuilder();
            html.append(getHeader("Đặt Hàng Thành Công"));
            html.append("")
            .append("")
            .append("✓")
            .append("Đặt Hàng Thành Công!")
            .append("Cảm ơn bạn đã tin tưởng TechStore. Đơn hàng của bạn đang được xử lý và sẽ giao sớm nhất.")
            .append("Về Trang Chủ")
            .append("");
            html.append(getFooter());
            sendResponse(exchange, html.toString());
            }
            }
            private static String renderProductCard(Product p) {
            return "" +
            "" +
            "" +
            "" + p.category + "" +
            "" + p.name + "" +
            "" + String.format("%,.0f", p.price) + " đ" +
            "+ Thêm vào giỏ" +
            "";
            }
            private static String getHeader(String title) {
            return "" +
            "" +
            "" + title + "" +
            "" +
            "* { box-sizing: border-box; margin: 0; padding: 0; font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif; }" +
            "body { background-color: #f3f4f6; color: #1f2937; display: flex; flex-direction: column; min-height: 100vh; }" +
            "nav { background: #111827; padding: 15px 40px; display: flex; justify-content: space-between; align-items: center; position: sticky; top: 0; z-index: 100; box-shadow: 0 2px 10px rgba(0,0,0,0.1); }" +
            ".logo { color: #38bdf8; font-size: 24px; font-weight: bold; text-decoration: none; }" +
            ".nav-links a { color: #e5e7eb; text-decoration: none; margin-left: 25px; font-weight: 500; transition: 0.3s; }" +
            ".nav-links a:hover { color: #38bdf8; }" +
            ".cart-badge { background: #ef4444; color: white; padding: 2px 8px; border-radius: 12px; font-size: 13px; margin-left: 5px; }" +
            ".hero { background: linear-gradient(135deg, #0f172a 0%, #1e3a8a 100%); color: white; text-align: center; padding: 80px 20px; }" +
            ".hero h1 { font-size: 42px; margin-bottom: 15px; }" +
            ".hero p { font-size: 18px; color: #cbd5e1; margin-bottom: 30px; }" +
            ".container { max-width: 1100px; margin: 40px auto; padding: 0 20px; flex: 1; width: 100%; }" +
            ".section-title { text-align: center; font-size: 28px; margin-bottom: 30px; color: #111827; }" +
            ".shop-header { text-align: center; margin-bottom: 40px; }" +
            ".shop-header h2 { font-size: 32px; margin-bottom: 10px; }" +
            ".shop-header p { color: #6b7280; }" +
            ".features { display: grid; grid-template-columns: repeat(auto-fit, minmax(250px, 1fr)); gap: 20px; margin-bottom: 50px; }" +
            ".feature-box { background: white; padding: 25px; border-radius: 10px; text-align: center; box-shadow: 0 2px 8px rgba(0,0,0,0.05); }" +
            ".feature-box h3 { margin-bottom: 10px; color: #2563eb; }" +
            ".product-grid { display: grid; grid-template-columns: repeat(auto-fill, minmax(280px, 1fr)); gap: 25px; }" +
            ".card { background: white; border-radius: 12px; overflow: hidden; box-shadow: 0 4px 12px rgba(0,0,0,0.06); transition: transform 0.2s; display: flex; flex-direction: column; }" +
            ".card:hover { transform: translateY(-5px); }" +
            ".card img { width: 100%; height: 200px; object-fit: cover; }" +
            ".card-body { padding: 20px; display: flex; flex-direction: column; flex: 1; }" +
            ".category { font-size: 12px; color: #6b7280; text-transform: uppercase; letter-spacing: 1px; margin-bottom: 5px; }" +
            ".card h3 { font-size: 18px; margin-bottom: 10px; color: #111827; }" +
            ".price { font-size: 20px; font-weight: bold; color: #dc2626; margin-bottom: 15px; margin-top: auto; }" +
            ".btn { display: inline-block; padding: 10px 18px; border-radius: 6px; text-decoration: none; font-weight: 600; text-align: center; border: none; cursor: pointer; transition: 0.2s; }" +
            ".btn-primary { background: #2563eb; color: white; }" +
            ".btn-primary:hover { background: #1d4ed8; }" +
            ".btn-outline { border: 2px solid #2563eb; color: #2563eb; background: transparent; }" +
            ".btn-outline:hover { background: #2563eb; color: white; }" +
            ".btn-success { background: #10b981; color: white; }" +
            ".btn-success:hover { background: #059669; }" +
            ".btn-danger { background: #ef4444; color: white; }" +
            ".btn-sm { padding: 6px 12px; font-size: 14px; }" +
            ".btn-lg { padding: 14px 28px; font-size: 16px; }" +
            ".btn-block { display: block; width: 100%; }" +
            ".cart-box { background: white; padding: 30px; border-radius: 12px; box-shadow: 0 4px 12px rgba(0,0,0,0.05); }" +
            "table { width: 100%; border-collapse: collapse; margin-bottom: 25px; }" +
            "th, td { padding: 15px; text-align: left; border-bottom: 1px solid #e5e7eb; }" +
            "th { background: #f9fafb; font-weight: 600; color: #374151; }" +
            ".badge { background: #e0f2fe; color: #0369a1; padding: 4px 10px; border-radius: 20px; font-size: 13px; }" +
            ".price-text { color: #dc2626; font-weight: bold; }" +
            ".cart-summary { border-top: 2px solid #f3f4f6; padding-top: 20px; display: flex; flex-direction: column; align-items: flex-end; }" +
            ".total-price { color: #dc2626; font-size: 26px; }" +
            ".checkout-form { display: flex; flex-direction: column; gap: 12px; width: 100%; max-width: 400px; margin-top: 20px; }" +
            ".checkout-form input { padding: 12px; border: 1px solid #d1d5db; border-radius: 6px; font-size: 15px; }" +
            ".empty-cart { text-align: center; background: white; padding: 50px; border-radius: 12px; }" +
            ".empty-cart p { font-size: 18px; color: #6b7280; margin-bottom: 20px; }" +
            "footer { background: #111827; color: #9ca3af; text-align: center; padding: 20px; margin-top: auto; }" +
            "" +
            "" +
            "⚡ TechStore" +
            "" +
            "Trang Chủ" +
            "Mua Hàng" +
            "Giỏ Hàng " + cart.size() + "" +
            "";
            }
            private static String getFooter() {
            return "© 2026 TechStore - Website Bán Hàng Xây Dựng Bằng Java Thuần";
            }
            private static void redirect(HttpExchange exchange, String location) throws IOException {
            exchange.getResponseHeaders().set("Location", location);
            exchange.sendResponseHeaders(302, -1);
            exchange.close();
            }
            private static void sendResponse(HttpExchange exchange, String response) throws IOException {
            byte[] bytes = response.getBytes(StandardCharsets.UTF_8);
            exchange.getResponseHeaders().set("Content-Type", "text/html; charset=UTF-8");
            exchange.sendResponseHeaders(200, bytes.length);
            try (OutputStream os = exchange.getResponseBody()) {
            os.write(bytes);
            }
            }
            }