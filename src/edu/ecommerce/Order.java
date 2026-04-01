package edu.ecommerce;

public class Order {
    private String orderId;
    private String customerName;
    private double total;

    public Order() {
        // default constructor
    }

    public Order(String orderId, String customerName) {
        this.orderId = orderId;
        this.customerName = customerName;
    }

    public String getOrderId() {
        return orderId;
    }

    public void setOrderId(String orderId) {
        this.orderId = orderId;
    }

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public double getTotal() {
        return total;
    }

    public double hitungTotal(OrderItem[] items) {
        double sum = 0.0;
        if (items != null) {
            for (OrderItem item : items) {
                if (item != null) {
                    sum += item.getSubtotal();
                }
            }
        }
        this.total = sum;
        return sum;
    }

    public void tampilkanRincian(OrderItem[] items) {
        System.out.println("Order ID      : " + orderId);
        System.out.println("Customer Name : " + customerName);
        if (items != null) {
            for (OrderItem item : items) {
                if (item == null) {
                    continue;
                }
                System.out.println("- " + item.getProductName() + " x" + item.getQuantity() +
                        " @ " + item.getPrice() + " = " + item.getSubtotal());
            }
        }
        System.out.println("Total: " + total);
    }

    public class OrderItem {
        private String productName;
        private double price;
        private int quantity;

        public OrderItem(String productName, double price, int quantity) {
            this.productName = productName;
            this.price = price;
            this.quantity = quantity;
        }

        public String getProductName() {
            return productName;
        }

        public double getPrice() {
            return price;
        }

        public int getQuantity() {
            return quantity;
        }

        public double getSubtotal() {
            return price * quantity;
        }
    }
}
