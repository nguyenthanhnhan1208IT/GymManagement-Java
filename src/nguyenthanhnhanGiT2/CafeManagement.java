package nguyenthanhnhanGiT2;

import java.util.*;

public class CafeManagement {

    // 1. Lớp Món nước
    static class MenuItem {
        String id;
        String name;
        double price;

        MenuItem(String id, String name, double price) {
            this.id = id;
            this.name = name;
            this.price = price;
        }

        @Override
        public String toString() {
            return String.format("%-6s | %-20s | %,10.0f đ", id, name, price);
        }
    }

    // 2. Lớp Chi tiết từng món trong hóa đơn
    static class OrderItem {
        MenuItem item;
        int quantity;

        OrderItem(MenuItem item, int quantity) {
            this.item = item;
            this.quantity = quantity;
        }

        double getSubtotal() {
            return item.price * quantity;
        }

        @Override
        public String toString() {
            return String.format("%-20s x%-3d = %,10.0f đ", item.name, quantity, getSubtotal());
        }
    }

    // 3. Lớp Đơn hàng của mỗi bàn
    static class TableOrder {
        int tableNumber;
        List<OrderItem> items = new ArrayList<>();

        TableOrder(int tableNumber) {
            this.tableNumber = tableNumber;
        }

        void addItem(MenuItem item, int qty) {
            if (qty <= 0) return;
            for (OrderItem oi : items) {
                if (oi.item.id.equalsIgnoreCase(item.id)) {
                    oi.quantity += qty;
                    return;
                }
            }
            items.add(new OrderItem(item, qty));
        }

        double getTotal() {
            double sum = 0;
            for (OrderItem oi : items) {
                sum += oi.getSubtotal();
            }
            return sum;
        }

        void printBill() {
            System.out.println("\n========= HÓA ĐƠN BÀN " + tableNumber + " =========");
            if (items.isEmpty()) {
                System.out.println("Bàn chưa gọi món nào.");
            } else {
                for (OrderItem oi : items) {
                    System.out.println(oi);
                }
                System.out.println("-----------------------------------");
                System.out.printf("TỔNG CỘNG: %,21.0f đ%n", getTotal());
            }
            System.out.println("===================================\n");
        }
    }

    // Dữ liệu hệ thống
    static Map<String, MenuItem> menu = new LinkedHashMap<>();
    static Map<Integer, TableOrder> activeTables = new HashMap<>();
    static double totalRevenue = 0;
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        initMenu();
        while (true) {
            System.out.println("====== QUẢN LÝ QUÁN CAFE ======");
            System.out.println("1. Xem thực đơn");
            System.out.println("2. Thêm món mới vào thực đơn");
            System.out.println("3. Gọi món cho bàn");
            System.out.println("4. Xem hóa đơn tạm tính của bàn");
            System.out.println("5. Thanh toán & trả bàn");
            System.out.println("6. Xem tổng doanh thu");
            System.out.println("0. Thoát");
            System.out.print("Chọn chức năng: ");

            String choice = sc.nextLine().trim();
            switch (choice) {
                case "1": showMenu(); break;
                case "2": addNewMenuItem(); break;
                case "3": orderForTable(); break;
                case "4": viewTableBill(); break;
                case "5": checkoutTable(); break;
                case "6": System.out.printf(">> Tổng doanh thu hiện tại: %,.0f đ%n%n", totalRevenue); break;
                case "0": System.out.println("Đã thoát chương trình."); return;
                default: System.out.println("Lựa chọn không hợp lệ!\n");
            }
        }
    }

    static void initMenu() {
        menu.put("CF01", new MenuItem("CF01", "Cà phê đen", 20000));
        menu.put("CF02", new MenuItem("CF02", "Cà phê sữa", 25000));
        menu.put("CF03", new MenuItem("CF03", "Bạc xỉu", 28000));
        menu.put("TR01", new MenuItem("TR01", "Trà đào cam sả", 35000));
        menu.put("MC01", new MenuItem("MC01", "Matcha đá xay", 40000));
    }

    static void showMenu() {
        System.out.println("\n------------- THỰC ĐƠN -------------");
        System.out.printf("%-6s | %-20s | %12s%n", "Mã", "Tên món", "Đơn giá");
        System.out.println("------------------------------------");
        for (MenuItem m : menu.values()) {
            System.out.println(m);
        }
        System.out.println("------------------------------------\n");
    }

    static void addNewMenuItem() {
        System.out.print("Nhập mã món mới (VD: ST01): ");
        String id = sc.nextLine().trim().toUpperCase();
        if (menu.containsKey(id)) {
            System.out.println("Mã món đã tồn tại!\n");
            return;
        }
        System.out.print("Nhập tên món: ");
        String name = sc.nextLine().trim();
        System.out.print("Nhập giá bán: ");
        try {
            double price = Double.parseDouble(sc.nextLine().trim());
            menu.put(id, new MenuItem(id, name, price));
            System.out.println(">> Đã thêm món thành công!\n");
        } catch (NumberFormatException e) {
            System.out.println("Giá bán phải là số!\n");
        }
    }

    static void orderForTable() {
        int tableNum = inputInt("Nhập số bàn: ");
        if (tableNum <= 0) return;

        TableOrder order = activeTables.computeIfAbsent(tableNum, TableOrder::new);
        showMenu();

        while (true) {
            System.out.print("Nhập mã món (hoặc gõ 'xong' để dừng): ");
            String code = sc.nextLine().trim().toUpperCase();
            if (code.equals("XONG")) break;

            MenuItem item = menu.get(code);
            if (item == null) {
                System.out.println("Không tìm thấy mã món!");
                continue;
            }
            int qty = inputInt("Nhập số lượng: ");
            if (qty > 0) {
                order.addItem(item, qty);
                System.out.println("-> Đã thêm " + qty + " " + item.name + " vào bàn " + tableNum);
            }
        }
        System.out.println();
    }

    static void viewTableBill() {
        int tableNum = inputInt("Nhập số bàn cần xem: ");
        TableOrder order = activeTables.get(tableNum);
        if (order == null) {
            System.out.println("Bàn " + tableNum + " hiện đang trống.\n");
        } else {
            order.printBill();
        }
    }

    static void checkoutTable() {
        int tableNum = inputInt("Nhập số bàn cần thanh toán: ");
        TableOrder order = activeTables.get(tableNum);
        if (order == null) {
            System.out.println("Bàn " + tableNum + " không có đơn hàng.\n");
            return;
        }
        order.printBill();
        totalRevenue += order.getTotal();
        activeTables.remove(tableNum);
        System.out.println(">> Đã thanh toán và dọn bàn " + tableNum + " thành công!\n");
    }

    static int inputInt(String prompt) {
        System.out.print(prompt);
        try {
            return Integer.parseInt(sc.nextLine().trim());
        } catch (NumberFormatException e) {
            System.out.println("Vui lòng nhập số nguyên hợp lệ!");
            return -1;
        }
    }
}
