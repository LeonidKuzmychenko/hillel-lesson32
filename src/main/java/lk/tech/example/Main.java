package lk.tech.example;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class Main {

    private static final Logger log = LoggerFactory.getLogger(Main.class);

    public static void main(String[] args) {
        log.info("Кур'єрський застосунок запущено");

        OrderRepository orderRepository = new OrderRepository();
        CourierRepository courierRepository = new CourierRepository();

        DeliveryService deliveryService = new DeliveryService(
                orderRepository,
                courierRepository
        );

        deliveryService.createOrder(
                201L,
                "Burger House",
                "просп. Шевченка, 15",
                350.00
        );

        deliveryService.createOrder(
                202L,
                "",
                "вул. Пушкінська, 20",
                270.00
        );

        deliveryService.createOrder(
                203L,
                "Coffee Point",
                "",
                120.00
        );

        deliveryService.createOrder(
                204L,
                "Taco Bar",
                "вул. Рішельєвська, 8",
                -50.00
        );

        deliveryService.assignCourier(201L);
        deliveryService.startDelivery(201L);
        deliveryService.completeDelivery(201L);

        deliveryService.assignCourier(102L);

        try {
            deliveryService.assignCourier(999L);
        } catch (Exception e) {
            log.error("Не вдалося призначити кур'єра для неіснуючого замовлення", e);
        }

        deliveryService.simulatePaymentFailure(201L);

        log.info("Кур'єрський застосунок завершив роботу");
    }
}