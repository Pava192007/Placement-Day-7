enum OrderStatus {
    PLACED("Your order has been placed."),
    SHIPPED("Your order has been shipped."),
    DELIVERED("Your order has been delivered."),
    CANCELLED("Your order has been cancelled.");

    private final String message;

    OrderStatus(String message) {
        this.message = message;
    }

    public String getMessage() {
        return message;
    }
}

public class OrderExample {
    public static void main(String[] args) {
        for (OrderStatus status : OrderStatus.values()) {
            System.out.println(status.name() + " : " + status.getMessage());
        }
    }
}
