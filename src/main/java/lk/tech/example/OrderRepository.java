package lk.tech.example;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

public class OrderRepository {

    private static final Logger log = LoggerFactory.getLogger(OrderRepository.class);

    private final Map<Long, Order> orders = new HashMap<>();

    public OrderRepository() {
        orders.put(101L, new Order(
                101L,
                "Піцерія Napoli",
                "вул. Дерибасівська, 10",
                420.50,
                OrderStatus.CREATED
        ));

        orders.put(102L, new Order(
                102L,
                "Sushi Master",
                "вул. Грецька, 5",
                780.00,
                OrderStatus.CANCELLED
        ));
    }

    public Optional<Order> findById(long id) {
        log.trace("Вхід у метод findById(id={})", id);

        Order order = orders.get(id);

        if (order == null) {
            log.debug("Замовлення не знайдено у сховищі: id={}", id);
        } else {
            log.debug(
                    "Замовлення знайдено: id={}, ресторан={}, адреса={}, статус={}",
                    order.id(),
                    order.restaurantName(),
                    order.customerAddress(),
                    order.status()
            );
        }

        log.trace("Вихід з методу findById(id={})", id);
        return Optional.ofNullable(order);
    }

    public void save(Order order) {
        log.trace("Вхід у метод save(order={})", order);

        orders.put(order.id(), order);

        log.debug("Замовлення збережено у сховищі: id={}, статус={}", order.id(), order.status());
        log.trace("Вихід з методу save(order={})", order);
    }
}