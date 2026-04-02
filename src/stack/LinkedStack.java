package stack;

import java.util.EmptyStackException;
import java.util.LinkedList;

/**
 * Concrete implementation of {@link Stack} backed by a {@link LinkedList}.
 * Follows SRP: only responsible for stack storage/retrieval mechanics.
 *
 * @param <T> the type of elements held in this stack
 */
public class LinkedStack<T> implements Stack<T> {

    private final LinkedList<T> elements;

    public LinkedStack() {
        this.elements = new LinkedList<>();
    }

    @Override
    public void push(T element) {
        if (element == null) {
            throw new IllegalArgumentException("Null elements are not allowed.");
        }
        elements.addFirst(element);
    }

    @Override
    public T pop() {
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
            throw new EmptyStackException();
        }
    }
}
