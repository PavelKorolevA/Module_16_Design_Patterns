package middle.task.one;

public class DrinkShop {
    private final DrinkFactory factory;

    public DrinkShop(DrinkFactory factory) {
        this.factory = factory;
    }

    public Drink orderDrink(String type) {
        Drink drink = factory.create(type);
        drink.makeDrink();
        drink.pourIntoCup();
        System.out.println("Вот ваш напиток!");
        return drink;
    }
}
