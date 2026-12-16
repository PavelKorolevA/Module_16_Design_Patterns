package hard.task.two;

public final class HolderSingleton {
    private HolderSingleton() {
    }

    private static final class Holder {
        private static final HolderSingleton INSTANCE = new HolderSingleton();
    }

    public static HolderSingleton getInstance() {
        return Holder.INSTANCE;
    }
}
