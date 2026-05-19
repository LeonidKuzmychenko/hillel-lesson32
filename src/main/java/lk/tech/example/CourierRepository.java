package lk.tech.example;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.List;
import java.util.Optional;

public class CourierRepository {

    private static final Logger log =
            LoggerFactory.getLogger(CourierRepository.class);

    private final List<Courier> couriers = List.of(
            new Courier(1L, "Олег", true, 4.9),
            new Courier(2L, "Марина", false, 4.7),
            new Courier(3L, "Андрій", true, 4.2)
    );

    public Optional<Courier> findBestAvailableCourier() {
        log.trace("Вхід у метод findBestAvailableCourier()");

        Optional<Courier> courier = couriers.stream()
                .peek(candidate -> log.debug(
                        "Перевіряємо кур'єра: id={}, ім'я={}, доступний={}, рейтинг={}",
                        candidate.id(),
                        candidate.name(),
                        candidate.available(),
                        candidate.rating()
                ))
                .filter(Courier::available)
                .max((first, second) -> Double.compare(first.rating(), second.rating()));

        if (courier.isPresent()) {
            Courier selectedCourier = courier.get();

            log.debug(
                    "Знайдено найкращого доступного кур'єра: id={}, ім'я={}, рейтинг={}",
                    selectedCourier.id(),
                    selectedCourier.name(),
                    selectedCourier.rating()
            );
        } else {
            log.warn("Немає доступних кур'єрів для доставки");
        }

        log.trace("Вихід з методу findBestAvailableCourier()");
        return courier;
    }
}