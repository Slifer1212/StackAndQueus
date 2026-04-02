package stack.browser;

import java.util.List;

/**
 * Responsible solely for rendering {@link BrowserHistory} state to the console.
 * Follows SRP: no business logic, only presentation.
 */
public class BrowserHistoryPrinter {

    private static final String SEPARATOR = "─".repeat(60);

    public void printCurrentPage(BrowserHistory history) {
        System.out.println(SEPARATOR);
        if (history.getCurrentPage() == null) {
            System.out.println("  No page currently open.");
        } else {
            System.out.println("  Current page  : " + history.getCurrentPage());
            System.out.printf ("  ◀  Can go back   : %s%n", history.canGoBack() ? "Yes" : "No");
            System.out.printf ("  ▶  Can go forward: %s%n", history.canGoForward() ? "Yes" : "No");
        }
        System.out.println(SEPARATOR);
    }

    public void printFullHistory(BrowserHistory history) {
        System.out.println("\n" + SEPARATOR);
        System.out.println(" FULL NAVIGATION HISTORY");
        System.out.println(SEPARATOR);

        List<Page> backHistory = history.getBackHistory();
        if (backHistory.isEmpty()) {
            System.out.println("  (no back history)");
        } else {
            System.out.println("  Back stack (oldest → newest):");
            for (int i = 0; i < backHistory.size(); i++) {
                System.out.printf("    %2d. %s%n", i + 1, backHistory.get(i));
            }
        }

        System.out.println();
        Page current = history.getCurrentPage();
        if (current != null) {
            System.out.println("  ► Current:");
            System.out.println("       " + current);
        }

        System.out.println();
        List<Page> forwardHistory = history.getForwardHistory();
        if (!forwardHistory.isEmpty()) {
            System.out.println("  Forward stack:");
            for (int i = 0; i < forwardHistory.size(); i++) {
                System.out.printf("    %2d. %s%n", i + 1, forwardHistory.get(i));
            }
        }

        System.out.println(SEPARATOR + "\n");
    }
}
