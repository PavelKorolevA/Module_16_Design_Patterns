package middle.task.one;

import java.util.Locale;

public class DrinkFactory {
    public Drink create(String type) {
        return switch (type.strip().toLowerCase(Locale.ROOT)) {
            case "coffee" -> new Coffee();
            case "juice" -> new Juice();
            case "tea" -> new Tea();
            default -> throw new IllegalArgumentException("Напиток не найден: " + type);
        };
    }
}
