package lk.tech.example;

public class OrderNotFoundException extends RuntimeException {

    public OrderNotFoundException(long orderId) {
        super("Замовлення не знайдено: orderId=" + orderId);
    }
}