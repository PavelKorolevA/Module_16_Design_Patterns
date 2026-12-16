package middle.task.two;

public class HomeTheater {
    private final Projector projector = new Projector();
    private final Speakers speakers = new Speakers();
    private final Player player = new Player();

    public void watchMovie(String title) {
        projector.turnOn();
        speakers.turnOn();
        player.play(title);
    }

    public void stopMovie() {
        player.stop();
        speakers.turnOff();
        projector.turnOff();
    }

    private static class Projector {
        void turnOn() {
            System.out.println("Проектор включён.");
        }

        void turnOff() {
            System.out.println("Проектор выключен.");
        }
    }

    private static class Speakers {
        void turnOn() {
            System.out.println("Колонки включены.");
        }

        void turnOff() {
            System.out.println("Колонки выключены.");
        }
    }

    private static class Player {
        void play(String title) {
            System.out.println("Начали просмотр: " + title);
        }

        void stop() {
            System.out.println("Воспроизведение остановлено.");
        }
    }
}
