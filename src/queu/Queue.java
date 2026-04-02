package queu;

import java.util.NoSuchElementException;

/**
 * Generic Queue interface following ISP.
 * Defines the FIFO contract.
 *
 * @param <T> the type of elements held in this queue
 */
public interface Queue<T> {

    /**
     * Adds an element at the rear of the queue.
     *
     * @param element the element to add
     */
    void enqueue(T element);

    /**
     * Removes and returns the element at the front of the queue.
     *
     * @return the front element
     * @throws NoSuchElementException if the queue is empty
     */
    T dequeue();

    /**
     * Returns the front element without removing it.
     *
     * @return the front element
     * @throws NoSuchElementException if the queue is empty
     */
    T peek();

    /**
     * Returns whether the queue contains no elements.
     */
    boolean isEmpty();

    /**
     * Returns the number of elements in the queue.
     */
    int size();
}
