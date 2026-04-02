package queu.bank;

import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;

/**
 * Immutable value object representing a bank customer waiting in line.
 * Follows SRP: only holds customer data.
 */
public final class Customer {

    private static final DateTimeFormatter TIME_FORMATTER =
            DateTimeFormatter.ofPattern("HH:mm:ss");

    /** Auto-incrementing ticket number generator. */
    private static final AtomicInteger TICKET_COUNTER = new AtomicInteger(1);

    private final int ticketNumber;
    private final String fullName;
    private final ServiceType serviceType;
    private final LocalTime arrivalTime;

    public Customer(String fullName, ServiceType serviceType) {
        if (fullName == null || fullName.isBlank()) {
            throw new IllegalArgumentException("Customer name must not be blank.");
        }
        Objects.requireNonNull(serviceType, "Service type must not be null.");
        this.ticketNumber = TICKET_COUNTER.getAndIncrement();
        this.fullName     = fullName.trim();
        this.serviceType  = serviceType;
        this.arrivalTime  = LocalTime.now();
    }

    public int getTicketNumber() { return ticketNumber; }
    public String getFullName()  { return fullName; }
    public ServiceType getServiceType() { return serviceType; }
    public LocalTime getArrivalTime()   { return arrivalTime; }

    /** Resets the ticket counter (useful for tests / new sessions). */
    public static void resetTicketCounter() {
        TICKET_COUNTER.set(1);
    }

    @Override
    public String toString() {
        return String.format("Ticket #%03d | %-25s | %-20s | Arrived: %s",
                ticketNumber, fullName, serviceType.getDisplayName(),
                arrivalTime.format(TIME_FORMATTER));
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Customer)) return false;
        Customer c = (Customer) o;
        return ticketNumber == c.ticketNumber;
    }

    @Override
    public int hashCode() {
        return Integer.hashCode(ticketNumber);
    }
}
