package edu.ecommerce;

public class MainApp {
    public static void main(String[] args) {
        Order order = new Order("ORD-001", "Putri");
        Order.OrderItem[] items = new Order.OrderItem[] {
                order.new OrderItem("Buku", 75000, 2),
                order.new OrderItem("Pulpen", 5000, 5),
                order.new OrderItem("Tas", 250000, 1)
        };

        order.hitungTotal(items);
        order.tampilkanRincian(items);
    }
}
