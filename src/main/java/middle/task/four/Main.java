package middle.task.four;

public class Main {
    public static void main(String[] args) {
        DeliveryContext context = new DeliveryContext(new CourierDelivery());
        System.out.println("Курьер: " + context.price(3));
        context.setStrategy(new Pickup());
        System.out.println("Самовывоз: " + context.price(3));
    }
}
