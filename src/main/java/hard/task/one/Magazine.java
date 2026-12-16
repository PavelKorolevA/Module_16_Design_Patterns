package hard.task.one;

import java.util.LinkedHashSet;
import java.util.List;
import java.util.Objects;
import java.util.Set;

public class Magazine {
    @FunctionalInterface
    public interface Subscriber {
        void onNewIssue(int issue);
    }

    private final Set<Subscriber> subscribers = new LinkedHashSet<>();
    private int issueNumber;

    public void subscribe(Subscriber subscriber) {
        subscribers.add(Objects.requireNonNull(subscriber));
    }

    public void unsubscribe(Subscriber subscriber) {
        subscribers.remove(subscriber);
    }

    public void publish() {
        int issue = ++issueNumber;
        for (Subscriber subscriber : List.copyOf(subscribers)) {
            subscriber.onNewIssue(issue);
        }
    }
}
