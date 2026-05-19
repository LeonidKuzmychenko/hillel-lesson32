package lk.tech.example;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class DeliveryService {

    private static final Logger log =
            LoggerFactory.getLogger(DeliveryService.class);

    private final OrderRepository orderRepository;
    private final CourierRepository courierRepository;

    public DeliveryService(
            OrderRepository orderRepository,
            CourierRepository courierRepository
    ) {
        this.orderRepository = orderRepository;
        this.courierRepository = courierRepository;
    }

    public void createOrder(long id, String restaurantName, String customerAddress, double price) {
        log.info(
                "Створюємо нове замовлення: id={}, ресторан={}, адреса={}",
                id,
                restaurantName,
                customerAddress
        );

        if (restaurantName == null || restaurantName.isBlank()) {
            log.warn("Замовлення відхилено: id={}, причина=назва ресторану порожня", id);
            return;
        }

        if (customerAddress == null || customerAddress.isBlank()) {
            log.warn("Замовлення відхилено: id={}, причина=адреса клієнта порожня", id);
            return;
        }

        if (price <= 0) {
            log.warn("Замовлення відхилено: id={}, причина=некоректна ціна, price={}", id, price);
            return;
        }

        Order order = new Order(
                id,
                restaurantName,
                customerAddress,
                price,
                OrderStatus.CREATED
        );

        orderRepository.save(order);

        log.info("Замовлення успішно створено: id={}, сума={}", id, price);
    }

    public void assignCourier(long orderId) {
        log.debug("Починаємо пошук кур'єра для замовлення: orderId={}", orderId);

        Order order = orderRepository.findById(orderId)
                .orElseThrow(() -> new OrderNotFoundException(orderId));

        log.trace(
                "Перевіряємо статус замовлення перед призначенням кур'єра: orderId={}, status={}",
                order.id(),
                order.status()
        );

        if (order.status() == OrderStatus.CANCELLED) {
            log.warn("Кур'єра не можна призначити: замовлення скасоване, orderId={}", order.id());
            return;
        }

        if (order.status() != OrderStatus.CREATED) {
            log.warn(
                    "Кур'єра не можна призначити: некоректний статус замовлення, orderId={}, status={}",
                    order.id(),
                    order.status()
            );
            return;
        }

        Courier courier = courierRepository.findBestAvailableCourier()
                .orElseThrow(() -> new IllegalStateException("Немає доступних кур'єрів"));

        Order updatedOrder = new Order(
                order.id(),
                order.restaurantName(),
                order.customerAddress(),
                order.price(),
                OrderStatus.ASSIGNED
        );

        orderRepository.save(updatedOrder);

        log.info(
                "Кур'єра призначено: orderId={}, courierId={}, courierName={}",
                order.id(),
                courier.id(),
                courier.name()
        );
    }

    public void startDelivery(long orderId) {
        log.debug("Починаємо доставку замовлення: orderId={}", orderId);

        Order order = orderRepository.findById(orderId)
                .orElseThrow(() -> new OrderNotFoundException(orderId));

        if (order.status() != OrderStatus.ASSIGNED) {
            log.warn(
                    "Доставку не можна почати: orderId={}, поточний статус={}",
                    order.id(),
                    order.status()
            );
            return;
        }

        Order updatedOrder = new Order(
                order.id(),
                order.restaurantName(),
                order.customerAddress(),
                order.price(),
                OrderStatus.DELIVERING
        );

        orderRepository.save(updatedOrder);

        log.info("Доставку розпочато: orderId={}, адреса={}", order.id(), order.customerAddress());
    }

    public void completeDelivery(long orderId) {
        log.debug("Завершуємо доставку замовлення: orderId={}", orderId);

        Order order = orderRepository.findById(orderId)
                .orElseThrow(() -> new OrderNotFoundException(orderId));

        if (order.status() != OrderStatus.DELIVERING) {
            log.warn(
                    "Доставку не можна завершити: orderId={}, поточний статус={}",
                    order.id(),
                    order.status()
            );
            return;
        }

        Order updatedOrder = new Order(
                order.id(),
                order.restaurantName(),
                order.customerAddress(),
                order.price(),
                OrderStatus.DELIVERED
        );

        orderRepository.save(updatedOrder);

        log.info("Замовлення успішно доставлено: orderId={}", order.id());
    }

    public void simulatePaymentFailure(long orderId) {
        log.debug("Імітуємо помилку оплати для замовлення: orderId={}", orderId);

        try {
            int paymentResult = 100 / 0;
            log.info("Оплата пройшла успішно: orderId={}, result={}", orderId, paymentResult);
        } catch (ArithmeticException e) {
            log.error("Помилка під час обробки оплати: orderId={}", orderId, e);
        }
    }
}