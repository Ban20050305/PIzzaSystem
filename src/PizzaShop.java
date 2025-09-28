import java.util.*;

public class PizzaShop {
    private Pizza[] menu;

    public PizzaShop() {
        menu = new Pizza[] {
                new Pizza("มาร์เกริต้า", 250),
                new Pizza("เปปเปอโรนี", 300),
                new Pizza("ฮาวายเอี้ยน", 280)
        };
    }

    public void showMenu() {
        System.out.println("\n===== เมนูพิซซ่า =====");
        for (int i = 0; i < menu.length; i++) {
            System.out.println((i + 1) + ". " + menu[i].getName() + " - " + menu[i].getPrice() + " บาท");
        }
        System.out.println("0. จบการสั่งซื้อ");
    }

    public void startOrder() {
        Scanner sc = new Scanner(System.in);

        // ข้อมูลลูกค้า
        System.out.print("ชื่อลูกค้า: ");
        String name = sc.nextLine();
        System.out.print("วันที่ (เช่น 2025-09-23): ");
        String date = sc.nextLine();
        System.out.print("เป็นสมาชิกหรือไม่ (y/n): ");
        boolean isMember = sc.nextLine().equalsIgnoreCase("y");
        System.out.print("สั่งแบบ (ทานที่ร้าน/กลับบ้าน): ");
        String dineOption = sc.nextLine();
        System.out.print("เป็นวันเกิดหรือไม่ (y/n): ");
        boolean isBirthday = sc.nextLine().equalsIgnoreCase("y");

        Customer customer = new Customer(name, date, isMember, dineOption, isBirthday);

        List<OrderItem> orders = new ArrayList<>();
        int total = 0;

        while (true) {
            showMenu();
            System.out.print("เลือกหมายเลขพิซซ่า: ");
            if (!sc.hasNextInt()) {
                System.out.println("กรุณากรอกตัวเลขเท่านั้น");
                sc.next();
                continue;
            }
            int choice = sc.nextInt();
            if (choice == 0) break;

            if (choice < 1 || choice > menu.length) {
                System.out.println("เลือกไม่ถูกต้อง");
                continue;
            }

            System.out.print("จำนวน: ");
            int qty = sc.nextInt();
            sc.nextLine(); // clear buffer

            orders.add(new OrderItem(menu[choice - 1], qty));
            total += menu[choice - 1].getPrice() * qty;
        }

        // โปรโมชั่น
        int discount = 0;
        String promo = "ไม่มี";

        if (customer.isBirthday()) {
            discount = (int)(total * 0.5);
            promo = "วันเกิด ลด 50%";
        } else if (customer.isMember()) {
            discount = (int)(total * 0.1);
            promo = "สมาชิก ลด 10%";
        }

        // ซื้อ 3 แถม 1
        int freePizzaValue = 0;
        int totalQty = orders.stream().mapToInt(OrderItem::getQuantity).sum();
        if (totalQty >= 3 && !customer.isBirthday()) { // วันเกิดไม่ใช้แถม
            int minPrice = orders.stream().mapToInt(o -> o.getPizza().getPrice()).min().orElse(0);
            freePizzaValue = minPrice;
            promo += " + ซื้อ 3 แถม 1";
        }

        int netPrice = total - discount - freePizzaValue;

        // แสดงใบเสร็จ
        System.out.println("\n===== ใบเสร็จ =====");
        System.out.println("ลูกค้า: " + customer.getName());
        System.out.println("วันที่: " + customer.getDate());
        System.out.println("สมาชิก: " + (customer.isMember() ? "ใช่" : "ไม่ใช่"));
        System.out.println("สั่งแบบ: " + customer.getDineOption());
        System.out.println("โปรโมชั่น: " + promo);
        System.out.println("\nรายการสั่งซื้อ:");
        for (OrderItem item : orders) {
            System.out.println(item.getPizza().getName() + " x" + item.getQuantity() + " = " + item.getTotalPrice() + " บาท");
        }
        System.out.println("ราคารวม: " + total + " บาท");
        System.out.println("ส่วนลด: " + discount + " บาท");
        if (freePizzaValue > 0) {
            System.out.println("แถมฟรี: " + freePizzaValue + " บาท");
        }
        System.out.println("ราคาสุทธิ: " + netPrice + " บาท");
        System.out.println("===================");
    }
}
