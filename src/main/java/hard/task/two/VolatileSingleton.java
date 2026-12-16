package hard.task.two;

public final class VolatileSingleton {
    private static volatile VolatileSingleton instance;

    private VolatileSingleton() {
    }

    public static VolatileSingleton getInstance() {
        VolatileSingleton current = instance;
        if (current == null) {
            synchronized (VolatileSingleton.class) {
                current = instance;
                if (current == null) {
                    current = new VolatileSingleton();
                    instance = current;
                }
            }
        }
        return current;
    }
}
