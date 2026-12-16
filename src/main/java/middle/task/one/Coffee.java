package middle.task.one;

public class Coffee extends Drink {
    @Override
    public void makeDrink() {
        System.out.println("Сварили кофе.");
    }

    @Override
    public void pourIntoCup() {
        System.out.println("Налили кофе в чашку.");
    }
}
