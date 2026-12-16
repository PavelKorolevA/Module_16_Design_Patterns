package hard.task.one;

public class Main {
    public static void main(String[] args) {
        Magazine magazine = new Magazine();
        Magazine.Subscriber anna = issue -> System.out.println("Анна получила выпуск " + issue);
        Magazine.Subscriber ivan = issue -> System.out.println("Иван получил выпуск " + issue);
        magazine.subscribe(anna);
        magazine.subscribe(ivan);
        magazine.publish();
        magazine.unsubscribe(anna);
        magazine.publish();
    }
}
