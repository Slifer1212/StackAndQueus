

import queu.bank.BankQueue;
import queu.bank.BankQueuePrinter;
import queu.bank.Customer;
import queu.bank.ServiceType;
import stack.browser.BrowserHistory;
import stack.browser.BrowserHistoryPrinter;

import java.util.EmptyStackException;
import java.util.NoSuchElementException;

public class Main {

    public static void main(String[] args) {
        runBrowserHistoryDemo();
        runBankQueueDemo();
    }

    // =========================================================================
    // PART I – Stack: Browser History
    // =========================================================================

    private static void runBrowserHistoryDemo() {
        System.out.println("\n" + "█".repeat(70));
        System.out.println("  PART I — STACK: Browser Navigation History");
        System.out.println("█".repeat(70) + "\n");

        BrowserHistory history = new BrowserHistory();
        BrowserHistoryPrinter printer = new BrowserHistoryPrinter();

        // --- Visit pages ---
        System.out.println(">>> Visiting: Google");
        history.visit("https://www.google.com", "Google");
        printer.printCurrentPage(history);

        System.out.println(">>> Visiting: Wikipedia – Data Structures");
        history.visit("https://en.wikipedia.org/wiki/Data_structure", "Wikipedia – Data Structures");
        printer.printCurrentPage(history);

        System.out.println(">>> Visiting: Stack Overflow");
        history.visit("https://stackoverflow.com", "Stack Overflow");
        printer.printCurrentPage(history);

        System.out.println(">>> Visiting: GitHub");
        history.visit("https://github.com", "GitHub");
        printer.printCurrentPage(history);

        // --- Show full history before going back ---
        printer.printFullHistory(history);

        // --- Go back ---
        System.out.println(">>> Going BACK...");
        history.goBack();
        printer.printCurrentPage(history);

        System.out.println(">>> Going BACK...");
        history.goBack();
        printer.printCurrentPage(history);

        // --- Go forward ---
        System.out.println(">>> Going FORWARD...");
        history.goForward();
        printer.printCurrentPage(history);

        // --- Visit a new page (should clear forward stack) ---
        System.out.println(">>> Visiting a NEW page from here: GitHub Actions");
        history.visit("https://github.com/features/actions", "GitHub Actions");
        printer.printCurrentPage(history);

        System.out.println(">>> Forward should be GONE now:");
        printer.printFullHistory(history);

        // --- Edge case: nothing to go back to ---
        System.out.println(">>> Going back to the beginning...");
        while (history.canGoBack()) {
            history.goBack();
        }
        printer.printCurrentPage(history);

        try {
            history.goBack();
        } catch (EmptyStackException e) {
            System.out.println(">>> Caught expected exception: cannot go back from the first page.\n");
        }
    }

    // =========================================================================
    // PART II – Queue: Bank Customer Service
    // =========================================================================

    private static void runBankQueueDemo() {
        System.out.println("\n" + "█".repeat(70));
        System.out.println("  PART II — QUEUE: Bank Customer Service");
        System.out.println("█".repeat(70) + "\n");

        BankQueue bankQueue    = new BankQueue();
        BankQueuePrinter printer = new BankQueuePrinter();

        // --- Customers arrive ---
        System.out.println(">>> Customers arriving at the bank...\n");
        bankQueue.enqueueCustomer(new Customer("Maria Fernandez",   ServiceType.DEPOSIT));
        bankQueue.enqueueCustomer(new Customer("Juan Perez",        ServiceType.LOAN_INQUIRY));
        bankQueue.enqueueCustomer(new Customer("Carlos Rodriguez",  ServiceType.WITHDRAWAL));
        bankQueue.enqueueCustomer(new Customer("Ana Gomez",         ServiceType.ACCOUNT_OPENING));
        bankQueue.enqueueCustomer(new Customer("Luis Martinez",     ServiceType.GENERAL_INQUIRY));

        printer.printWaitingList(bankQueue);

        // --- Serve first customer ---
        System.out.println(">>> Calling next customer to the teller...");
        bankQueue.serveNextCustomer();
        printer.printTellerWindow(bankQueue);
        printer.printWaitingList(bankQueue);

        // --- Finish service, call next ---
        System.out.println(">>> Finishing service for current customer...");
        bankQueue.finishCurrentService();

        System.out.println(">>> Calling next customer...");
        bankQueue.serveNextCustomer();
        printer.printTellerWindow(bankQueue);
        printer.printWaitingList(bankQueue);

        // --- A new customer arrives while someone is being served ---
        System.out.println(">>> New customer arrives: Pedro Sanchez (Withdrawal)");
        bankQueue.enqueueCustomer(new Customer("Pedro Sanchez", ServiceType.WITHDRAWAL));
        printer.printWaitingList(bankQueue);

        // --- Serve all remaining customers ---
        System.out.println(">>> Serving all remaining customers one by one...\n");
        bankQueue.finishCurrentService();
        while (!bankQueue.isQueueEmpty()) {
            bankQueue.serveNextCustomer();
            printer.printTellerWindow(bankQueue);
            bankQueue.finishCurrentService();
        }

        // --- Edge case: empty queue ---
        try {
            bankQueue.serveNextCustomer();
        } catch (NoSuchElementException e) {
            System.out.println(">>> Caught expected exception: " + e.getMessage() + "\n");
        }

        // --- Daily summary ---
        printer.printDailySummary(bankQueue);
    }
}
