package hard.task.two;

public class Main {
    public static void main(String[] args) {
        System.out.println("Enum: " + (EnumSingleton.INSTANCE == EnumSingleton.INSTANCE));
        System.out.println("Holder: " + (HolderSingleton.getInstance() == HolderSingleton.getInstance()));
        System.out.println("Double-checked locking: " + (VolatileSingleton.getInstance() == VolatileSingleton.getInstance()));
        System.out.println("Синхронизированный доступ: " + (SynchronizedSingleton.getInstance() == SynchronizedSingleton.getInstance()));
    }
}
