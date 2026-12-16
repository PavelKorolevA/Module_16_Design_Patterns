package middle.task.one;

public class Tea extends Drink {
    @Override
    public void makeDrink() {
        System.out.println("Заварили чай.");
    }

    @Override
    public void pourIntoCup() {
        System.out.println("Налили чай в чашку.");
    }
}
