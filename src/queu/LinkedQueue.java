package queu;

import java.util.LinkedList;
import java.util.NoSuchElementException;

/**
 * Concrete FIFO implementation backed by a {@link LinkedList}.
 * Follows SRP: manages queue storage/retrieval only.
 *
 * @param <T> the type of elements
 */
public class LinkedQueue<T> implements Queue<T> {

    private final LinkedList<T> elements;

    public LinkedQueue() {
        this.elements = new LinkedList<>();
    }

    @Override
    public void enqueue(T element) {
        if (element == null) {
            throw new IllegalArgumentException("Null elements are not allowed.");
        }
        elements.addLast(element);
    }

    @Override
    public T dequeue() {
        ensureNotEmpty();
        return elements.removeFirst();
    }

    @Override
    public T peek() {
        ensureNotEmpty();
        return elements.getFirst();
    }

    @Override
    public boolean isEmpty() {
        return elements.isEmpty();
    }

    @Override
    public int size() {
        return elements.size();
    }

    // -------------------------------------------------------------------------
    // Private helpers
    // -------------------------------------------------------------------------

    private void ensureNotEmpty() {
        if (isEmpty()) {
            throw new NoSuchElementException("The queue is empty.");
        }
    }
}
