package middle.task.four;

import java.util.Objects;

public class DeliveryContext {
    private DeliveryStrategy strategy;

    public DeliveryContext(DeliveryStrategy strategy) {
        this.strategy = Objects.requireNonNull(strategy);
    }

    public void setStrategy(DeliveryStrategy strategy) {
        this.strategy = Objects.requireNonNull(strategy);
    }

    public int price(int kilograms) {
        if (kilograms <= 0) {
            throw new IllegalArgumentException("Вес должен быть положительным.");
        }
        return strategy.price(kilograms);
    }
}
