package nguyenthanhnhanGiT2;

// Xử lý thêm sản phẩm vào giỏ
static class AddToCartHandler implements HttpHandler {
    @Override
    public void handle(HttpExchange exchange) throws IOException {
        String query = exchange.getRequestURI().getQuery(); // Lấy chuỗi ?id=...
        if (query != null && query.startsWith("id=")) {
            int id = Integer.parseInt(query.split("=")[1]); // Đã thêm [1] để lấy giá trị ID
            for (Product p : products) {
                if (p.id == id) {
                    cart.add(p);
                    break;
                }
            }
        }
        // Chuyển hướng quay lại trang chủ
        exchange.getResponseHeaders().set("Location", "/");
        exchange.sendResponseHeaders(302, -1);
        exchange.close(); // Đóng luồng phản hồi cho chuẩn xác
    }
}
