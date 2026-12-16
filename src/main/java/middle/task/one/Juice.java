package middle.task.one;

public class Juice extends Drink {
    @Override
    public void makeDrink() {
        System.out.println("Отжали сок.");
    }

    @Override
    public void pourIntoCup() {
        System.out.println("Налили сок в стакан.");
    }
}
