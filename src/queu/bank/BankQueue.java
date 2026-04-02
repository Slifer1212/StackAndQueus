package queu.bank;


import queu.LinkedQueue;
import queu.Queue;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Optional;

/**
 * Service that models the customer waiting queue of a bank branch.
 *
 * <p>Follows SRP: exclusively manages queue state (arrival / attention).
 * Follows OCP: extending to priority queues would not require modifying
 * this class — a new implementation of {@link Queue} would suffice.
 */
public class BankQueue {

    private final Queue<Customer> waitingQueue;
    private Customer currentlyBeingServed;
    private int totalServedToday;

    public BankQueue() {
        this.waitingQueue      = new LinkedQueue<>();
        this.currentlyBeingServed = null;
        this.totalServedToday  = 0;
    }

    // -------------------------------------------------------------------------
    // Public API
    // -------------------------------------------------------------------------

    /**
     * Adds a new customer to the end of the queue.
     *
     * @param customer the arriving customer
     */
    public void enqueueCustomer(Customer customer) {
        waitingQueue.enqueue(customer);
    }

    /**
     * Calls the next customer to be served (dequeues from the front).
     * Sets them as the currently-attended customer.
     *
     * @return the customer now being served
     * @throws NoSuchElementException if the queue is empty
     */
    public Customer serveNextCustomer() {
        if (waitingQueue.isEmpty()) {
            throw new NoSuchElementException("No customers are waiting.");
        }
        if (currentlyBeingServed != null) {
            totalServedToday++;
        }
        currentlyBeingServed = waitingQueue.dequeue();
        return currentlyBeingServed;
    }

    /**
     * Marks the current service as finished and clears the teller window.
     */
    public void finishCurrentService() {
        if (currentlyBeingServed == null) {
            throw new IllegalStateException("No customer is currently being served.");
        }
        totalServedToday++;
        currentlyBeingServed = null;
    }

    /**
     * Returns the customer at the front of the waiting queue, without removing them.
     *
     * @return {@link Optional} with the next customer, or empty if queue is empty
     */
    public Optional<Customer> peekNextCustomer() {
        if (waitingQueue.isEmpty()) {
            return Optional.empty();
        }
        return Optional.of(waitingQueue.peek());
    }

    /**
     * Returns an unmodifiable snapshot of the current waiting list.
     * Position 0 is the next to be called.
     *
     * @return list of waiting customers
     */
    public List<Customer> getWaitingList() {
        List<Customer> snapshot = new ArrayList<>();
        Queue<Customer> temp = new LinkedQueue<>();

        while (!waitingQueue.isEmpty()) {
            Customer c = waitingQueue.dequeue();
            snapshot.add(c);
            temp.enqueue(c);
        }
        while (!temp.isEmpty()) {
            waitingQueue.enqueue(temp.dequeue());
        }
        return Collections.unmodifiableList(snapshot);
    }

    /**
     * Returns the customer currently being served, or {@code null} if the teller is free.
     */
    public Customer getCurrentlyBeingServed() {
        return currentlyBeingServed;
    }

    /**
     * Returns whether the waiting queue is empty.
     */
    public boolean isQueueEmpty() {
        return waitingQueue.isEmpty();
    }

    /**
     * Returns the number of customers currently waiting.
     */
    public int getWaitingCount() {
        return waitingQueue.size();
    }

    /**
     * Returns how many customers have been fully served today.
     */
    public int getTotalServedToday() {
        return totalServedToday;
    }
}
