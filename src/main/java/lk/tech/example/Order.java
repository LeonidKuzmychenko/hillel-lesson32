package lk.tech.example;

public record Order(
        long id,
        String restaurantName,
        String customerAddress,
        double price,
        OrderStatus status
) {
}