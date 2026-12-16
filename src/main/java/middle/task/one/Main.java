package middle.task.one;

public class Main {
    public static void main(String[] args) {
        DrinkShop shop = new DrinkShop(new DrinkFactory());
        try {
            shop.orderDrink(args.length == 0 ? "juice" : args[0]);
        } catch (IllegalArgumentException exception) {
            System.err.println(exception.getMessage());
        }
    }
}
