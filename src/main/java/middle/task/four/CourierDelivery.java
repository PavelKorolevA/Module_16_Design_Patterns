package middle.task.four;

public class CourierDelivery implements DeliveryStrategy {
    @Override
    public int price(int kilograms) {
        return Math.addExact(200, Math.multiplyExact(30, kilograms));
    }
}
