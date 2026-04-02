package queu.bank;

import java.util.List;

/**
 * Responsible solely for rendering {@link BankQueue} state to the console.
 * Follows SRP: no business logic whatsoever.
 */
public class BankQueuePrinter {

    private static final String SEPARATOR = "═".repeat(70);
    private static final String THIN_LINE = "─".repeat(70);

    public void printTellerWindow(BankQueue bankQueue) {
        System.out.println("\n" + THIN_LINE);
        System.out.println("  🏦 TELLER WINDOW");
        System.out.println(THIN_LINE);
        Customer current = bankQueue.getCurrentlyBeingServed();
        if (current == null) {
            System.out.println(" Teller is currently free.");
        } else {
            System.out.println(" NOW SERVING:");
            System.out.println("     " + current);
        }
        System.out.println(THIN_LINE);
    }

    public void printWaitingList(BankQueue bankQueue) {
        System.out.println("\n" + SEPARATOR);
        System.out.println("  🕐 WAITING QUEUE  —  " + bankQueue.getWaitingCount() + " customer(s) in line");
        System.out.println(SEPARATOR);
        List<Customer> waitingList = bankQueue.getWaitingList();
        if (waitingList.isEmpty()) {
            System.out.println("  (queue is empty)");
        } else {
            for (int i = 0; i < waitingList.size(); i++) {
                String arrow = (i == 0) ? " ▶ " : "   ";
                System.out.printf("  %s%2d. %s%n", arrow, i + 1, waitingList.get(i));
            }
        }
        System.out.println(SEPARATOR);
    }

    public void printDailySummary(BankQueue bankQueue) {
        System.out.println("\n" + SEPARATOR);
        System.out.println("  📊 END-OF-DAY SUMMARY");
        System.out.println(SEPARATOR);
        System.out.printf("  Total customers served today : %d%n", bankQueue.getTotalServedToday());
        System.out.printf("  Customers still waiting      : %d%n", bankQueue.getWaitingCount());
        System.out.println(SEPARATOR + "\n");
    }
}
