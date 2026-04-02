package stack.browser;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Objects;

/**
 * Immutable value object representing a visited web page.
 * Follows SRP: only holds page-related data.
 */
public final class Page {

    private static final DateTimeFormatter FORMATTER =
            DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    private final String url;
    private final String title;
    private final LocalDateTime visitedAt;

    public Page(String url, String title) {
        if (url == null || url.isBlank()) {
            throw new IllegalArgumentException("URL must not be null or blank.");
        }
        if (title == null || title.isBlank()) {
            throw new IllegalArgumentException("Title must not be null or blank.");
        }
        this.url = url;
        this.title = title;
        this.visitedAt = LocalDateTime.now();
    }

    public String getUrl() {
        return url;
    }

    public String getTitle() {
        return title;
    }

    public LocalDateTime getVisitedAt() {
        return visitedAt;
    }

    @Override
    public String toString() {
        return String.format("[%s] %s  <%s>", visitedAt.format(FORMATTER), title, url);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Page)) return false;
        Page page = (Page) o;
        return Objects.equals(url, page.url) && Objects.equals(visitedAt, page.visitedAt);
    }

    @Override
    public int hashCode() {
        return Objects.hash(url, visitedAt);
    }
}
