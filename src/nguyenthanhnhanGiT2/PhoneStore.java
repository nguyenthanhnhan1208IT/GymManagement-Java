package nguyenthanhnhanGiT2;

package nguyenthanhnhanGiT2;

import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpServer;

import java.io.IOException;
import java.io.OutputStream;
import java.net.InetSocketAddress;
import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class PhoneStore {

    private static final String LT = String.valueOf((char) 60);
    private static final String GT = String.valueOf((char) 62);

    private static String el(String tag, String attrs, String content) {
        String a = (attrs == null || attrs.isEmpty()) ? "" : " " + attrs;
        return LT + tag + a + GT + content + LT + "/" + tag + GT;
    }

    private static String emptyEl(String tag, String attrs) {
        String a = (attrs == null || attrs.isEmpty()) ? "" : " " + attrs;
        return LT + tag + a + GT;
    }

    static class Phone {
        int id;
        String name, brand, badge, specs;
        double price;

        Phone(int id, String name, String brand, double price, String badge, String specs) {
            this.id = id;
            this.name = name;
            this.brand = brand;
            this.price = price;
            this.badge = badge;
            this.specs = specs;
        }
    }

    private static List<Phone> getSamplePhones() {
        List<Phone> list = new ArrayList<>();
        list.add(new Phone(1, "iPhone 16 Pro Max 256GB", "Apple", 34990000, "Mới ra mắt", "6.9 inch Super Retina XDR | Chip A18 Pro | Titan Tự Nhiên"));
        list.add(new Phone(2, "Samsung Galaxy S24 Ultra 5G", "Samsung", 29990000, "Bán chạy", "6.8 inch QHD+ 120Hz | Snapdragon 8 Gen 3 | Bút S-Pen"));
        list.add(new Phone(3, "Xiaomi 14 Ultra 512GB", "Xiaomi", 24990000, "Camera Leica", "6.73 inch AMOLED | Snapdragon 8 Gen 3 | Sạc nhanh 90W"));
        list.add(new Phone(4, "iPhone 15 128GB Chính hãng", "Apple", 19690000, "Giảm 15%", "6.1 inch OLED | Chip A16 Bionic | Camera 48MP"));
        list.add(new Phone(5, "Samsung Galaxy Z Flip6 5G", "Samsung", 23490000, "Gập thời thượng", "Màn hình gập 6.7 inch | RAM 12GB | Galaxy AI"));
        list.add(new Phone(6, "OPPO Find X7 Ultra", "OPPO", 21500000, "Flagship", "Màn hình 2K LTPO | 4 Camera 50MP Hasselblad | Pin 5000mAh"));
        list.add(new Phone(7, "Xiaomi Redmi Note 13 Pro+", "Xiaomi", 8490000, "Giá tốt", "Màn hình cong 1.5K 120Hz | Camera 200MP | Sạc 120W"));
        list.add(new Phone(8, "OPPO Reno12 5G 256GB", "OPPO", 11990000, "Trả góp 0%", "Màn hình cong 3D | Dimensity 7300 | Thiết kế siêu mỏng"));
        return list;
    }

    public static void main(String[] args) throws IOException {
        HttpServer server = HttpServer.create(new InetSocketAddress(0), 0);
        int port = server.getAddress().getPort();

        server.createContext("/", PhoneStore::handleRequest);
        server.setExecutor(null);
        server.start();

        System.out.println("============================================================");
        System.out.println("WEB BAN DIEN THOAI TECHMOBILE DA CHAY THANH CONG!");
        System.out.println("Hay bam vao link nay: http://localhost:" + port);
        System.out.println("============================================================");
    }

    private static void handleRequest(HttpExchange exchange) throws IOException {
        try {
            Map<String, String> params = parseQuery(exchange.getRequestURI().getRawQuery());
            String keyword = params.getOrDefault("q", "").trim();
            String selectedBrand = params.getOrDefault("brand", "All");

            DecimalFormat df = new DecimalFormat("#,###");
            List<Phone> allPhones = getSamplePhones();
            List<Phone> filtered = new ArrayList<>();

            for (Phone p : allPhones) {
                boolean matchBrand = "All".equalsIgnoreCase(selectedBrand) || p.brand.equalsIgnoreCase(selectedBrand);
                boolean matchKey = keyword.isEmpty() || p.name.toLowerCase().contains(keyword.toLowerCase()) || p.specs.toLowerCase().contains(keyword.toLowerCase());
                if (matchBrand && matchKey) {
                    filtered.add(p);
                }
            }

            String css =
                "* { box-sizing: border-box; font-family: 'Segoe UI', Arial, sans-serif; }" +
                "body { margin: 0; background: #f4f6f9; color: #222; }" +
                ".header { background: linear-gradient(135deg, #0f172a 0%, #1e3a8a 100%); color: white; padding: 16px 40px; display: flex; justify-content: space-between; align-items: center; flex-wrap: wrap; gap: 15px; box-shadow: 0 2px 10px rgba(0,0,0,0.15); }" +
                ".logo { font-size: 24px; font-weight: 800; letter-spacing: 0.5px; color: #38bdf8; text-decoration: none; }" +
                ".logo span { color: white; }" +
                ".search-box { display: flex; gap: 8px; flex: 1; max-width: 450px; }" +
                ".search-box input { flex: 1; padding: 10px 14px; border: none; border-radius: 6px; font-size: 14px; }" +
                ".search-box button { padding: 10px 18px; background: #0284c7; color: white; border: none; border-radius: 6px; font-weight: bold; cursor: pointer; }" +
                ".cart-btn { background: #f59e0b; color: #111; padding: 10px 18px; border-radius: 6px; font-weight: bold; cursor: pointer; border: none; font-size: 14px; }" +
                ".container { max-width: 1200px; margin: 25px auto; padding: 0 20px; display: grid; grid-template-columns: 1fr 320px; gap: 24px; }" +
                "@media (max-width: 900px) { .container { grid-template-columns: 1fr; } }" +
                ".filter-bar { display: flex; gap: 10px; flex-wrap: wrap; margin-bottom: 20px; }" +
                ".filter-btn { padding: 8px 18px; border-radius: 20px; text-decoration: none; font-size: 14px; font-weight: 600; background: white; color: #333; border: 1px solid #ddd; }" +
                ".filter-btn.active { background: #1e3a8a; color: white; border-color: #1e3a8a; }" +
                ".grid { display: grid; grid-template-columns: repeat(auto-fill, minmax(250px, 1fr)); gap: 20px; }" +
                ".card { background: white; border-radius: 12px; padding: 18px; box-shadow: 0 2px 8px rgba(0,0,0,0.06); display: flex; flex-direction: column; justify-content: space-between; border: 1px solid #eee; }" +
                ".card:hover { transform: translateY(-3px); transition: 0.2s; box-shadow: 0 8px 20px rgba(0,0,0,0.1); }" +
                ".badge { display: inline-block; background: #fee2e2; color: #dc2626; font-size: 11px; font-weight: bold; padding: 4px 10px; border-radius: 12px; margin-bottom: 10px; width: fit-content; }" +
                ".phone-thumb { height: 110px; background: linear-gradient(135deg, #e0f2fe, #f1f5f9); border-radius: 8px; display: flex; align-items: center; justify-content: center; font-weight: 800; color: #0369a1; font-size: 18px; margin-bottom: 12px; }" +
                ".phone-name { font-size: 16px; font-weight: 700; margin: 0 0 6px; color: #0f172a; }" +
                ".phone-specs { font-size: 12px; color: #64748b; line-height: 1.5; margin-bottom: 14px; }" +
                ".phone-price { font-size: 18px; font-weight: 800; color: #dc2626; margin-bottom: 12px; }" +
                ".btn-buy { width: 100%; padding: 10px; background: #1e3a8a; color: white; border: none; border-radius: 8px; font-weight: 600; cursor: pointer; }" +
                ".btn-buy:hover { background: #1d4ed8; }" +
                ".cart-panel { background: white; border-radius: 12px; padding: 20px; box-shadow: 0 2px 10px rgba(0,0,0,0.08); height: fit-content; position: sticky; top: 20px; }" +
                ".cart-title { margin: 0 0 15px; font-size: 18px; color: #0f172a; border-bottom: 2px solid #f1f5f9; padding-bottom: 10px; }" +
                ".cart-list { list-style: none; padding: 0; margin: 0 0 15px; max-height: 320px; overflow-y: auto; }" +
                ".cart-item { display: flex; justify-content: space-between; align-items: center; padding: 8px 0; border-bottom: 1px dashed #e2e8f0; font-size: 13px; }" +
                ".btn-del { background: #ef4444; color: white; border: none; border-radius: 4px; padding: 2px 7px; cursor: pointer; font-size: 11px; }" +
                ".cart-total { display: flex; justify-content: space-between; font-size: 16px; font-weight: 800; color: #dc2626; margin: 15px 0; }" +
                ".btn-checkout { width: 100%; padding: 12px; background: #16a34a; color: white; border: none; border-radius: 8px; font-weight: bold; font-size: 15px; cursor: pointer; }" +
                ".footer { text-align: center; padding: 25px; color: #64748b; font-size: 13px; margin-top: 30px; }";

            String js =
                "let cart = [];" +
                "function addToCart(name, price) {" +
                "  cart.push({name: name, price: price});" +
                "  updateCartUI();" +
                "}" +
                "function removeItem(idx) {" +
                "  cart.splice(idx, 1);" +
                "  updateCartUI();" +
                "}" +
                "function updateCartUI() {" +
                "  const list = document.getElementById('cart-list');" +
                "  const countEl = document.getElementById('cart-count');" +
                "  const totalEl = document.getElementById('cart-total');" +
                "  list.innerHTML = '';" +
                "  let total = 0;" +
                "  if (cart.length === 0) {" +
                "    list.innerHTML = '<li style=\"color:#94a3b8;text-align:center;padding:15px 0;\">Chưa có sản phẩm trong giỏ</li>';" +
                "  } else {" +
                "    cart.forEach((item, i) => {" +
                "      total += item.price;" +
                "      const li = document.createElement('li');" +
                "      li.className = 'cart-item';" +
                "      li.innerHTML = LT + 'span' + GT + item.name + LT + 'br' + GT + LT + 'b' + GT + item.price.toLocaleString('vi-VN') + ' đ' + LT + '/b' + GT + LT + '/span' + GT +" +

               
                "      list.appendChild(li);" +
                "    });" +
                "  }" +
                "  countEl.innerText = cart.length;" +
                "  totalEl.innerText = total.toLocaleString('vi-VN') + ' đ';" +
                "}" +
                "function checkout() {" +
                "  if (cart.length === 0) { alert('Giỏ hàng của bạn đang trống!'); return; }" +
                "  alert('Đặt hàng thành công! Cảm ơn bạn đã mua sắm tại TechMobile.');" +
                "  cart = [];" +
                "  updateCartUI();" +
                "}";
                // Thanh Header
                String header = el("div", "class='header'",
                el("a", "href='/' class='logo'", "TECH" + el("span", "", "MOBILE")) +
                el("form", "method='GET' action='/' class='search-box'",
                emptyEl("input", "type='hidden' name='brand' value='" + selectedBrand + "'") +
                emptyEl("input", "type='text' name='q' value='" + escapeHtml(keyword) + "' placeholder='Tìm iPhone, Samsung, Xiaomi...'") +
                el("button", "type='submit'", "Tìm kiếm")) +
                el("div", "class='cart-btn'", "Giỏ hàng (" + el("span", "id='cart-count'", "0") + ")"));
                // Thanh lọc hãng
                String[] brands = {"All", "Apple", "Samsung", "Xiaomi", "OPPO"};
                StringBuilder filterHtml = new StringBuilder();
                for (String b : brands) {
                String label = "All".equals(b) ? "Tất cả sản phẩm" : b;
                String cls = b.equalsIgnoreCase(selectedBrand) ? "filter-btn active" : "filter-btn";
                filterHtml.append(el("a", "href='/?brand=" + b + "' class='" + cls + "'", label));
                }
                // Lưới sản phẩm
                StringBuilder cardsHtml = new StringBuilder();
                if (filtered.isEmpty()) {
                cardsHtml.append(el("p", "style='color:#64748b;'", "Không tìm thấy điện thoại nào phù hợp."));
                } else {
                for (Phone p : filtered) {
                String safeName = p.name.replace("'", "");
                String card = el("div", "class='card'",
                el("div", "",
                el("span", "class='badge'", p.badge) +
                el("div", "class='phone-thumb'", p.brand.toUpperCase()) +
                el("h3", "class='phone-name'", p.name) +
                el("p", "class='phone-specs'", p.specs)) +
                el("div", "",
                el("div", "class='phone-price'", df.format(p.price) + " đ") +
                el("button", "class='btn-buy' onclick="addToCart('" + safeName + "', " + (long) p.price + ")"", "+ Thêm vào giỏ")));
                cardsHtml.append(card);
                }
                }
                String leftCol = el("div", "",
                el("div", "class='filter-bar'", filterHtml.toString()) +
                el("div", "class='grid'", cardsHtml.toString()));
                String rightCol = el("div", "class='cart-panel'",
                el("h3", "class='cart-title'", "Giỏ hàng của bạn") +
                el("ul", "id='cart-list' class='cart-list'",
                el("li", "style='color:#94a3b8;text-align:center;padding:15px 0;'", "Chưa có sản phẩm trong giỏ")) +
                el("div", "class='cart-total'",
                el("span", "", "Tổng cộng:") +
                el("span", "id='cart-total'", "0 đ")) +
                el("button", "class='btn-checkout' onclick='checkout()'", "Thanh toán ngay"));
                String html = emptyEl("!DOCTYPE html", "") +
                LT + "html lang='vi'" + GT +
                el("head", "",
                emptyEl("meta", "charset='UTF-8'") +
                el("title", "", "TechMobile - Cửa Hàng Điện Thoại Chính Hãng") +
                el("style", "", css)) +
                LT + "body" + GT +
                header +
                el("div", "class='container'", leftCol + rightCol) +
                el("div", "class='footer'", "2026 TechMobile Store - Hệ thống bán lẻ điện thoại di động") +
                el("script", "", js) +
                LT + "/body" + GT +
                LT + "/html" + GT;
                byte[] bytes = html.getBytes(StandardCharsets.UTF_8);
                exchange.getResponseHeaders().set("Content-Type", "text/html; charset=UTF-8");
                exchange.sendResponseHeaders(200, bytes.length);
                try (OutputStream os = exchange.getResponseBody()) {
                os.write(bytes);
                }
                } catch (Throwable e) {
                e.printStackTrace();
                String err = "Loi server: " + e.getMessage();
                byte[] b = err.getBytes(StandardCharsets.UTF_8);
                exchange.sendResponseHeaders(500, b.length);
                try (OutputStream os = exchange.getResponseBody()) {
                os.write(b);
                }
                }
                }
                private static String escapeHtml(String s) {
                if (s == null) return "";
                return s;

                }
                private static Map<String, String> parseQuery(String rawQuery) {
                Map<String, String> map = new HashMap<>();
                if (rawQuery == null || rawQuery.isEmpty()) return map;
                for (String pair : rawQuery.split("&")) {
                int eqIdx = pair.indexOf('=');
                if (eqIdx > 0) {
                String key = URLDecoder.decode(pair.substring(0, eqIdx), StandardCharsets.UTF_8);
                String val = URLDecoder.decode(pair.substring(eqIdx + 1), StandardCharsets.UTF_8);
                map.put(key, val);
                }
                }
                return map;
                }
                }