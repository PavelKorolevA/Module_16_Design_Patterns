package middle.task.three;

import java.util.Optional;

final class SupportHandler {
    enum Category { BILLING, TECHNICAL, OTHER }

    private final Category category;
    private final String team;
    private final SupportHandler next;

    SupportHandler(Category category, String team, SupportHandler next) {
        this.category = category;
        this.team = team;
        this.next = next;
    }

    Optional<String> handle(Category request) {
        if (category == request) {
            return Optional.of(team);
        }
        return next == null ? Optional.empty() : next.handle(request);
    }
}
