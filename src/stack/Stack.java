package stack;

/**
 * Generic Stack interface following ISP (Interface Segregation Principle).
 * Defines the contract for stack operations.
 *
 * @param <T> the type of elements held in this stack
 */
public interface Stack<T> {

    /**
     * Pushes an element onto the top of the stack.
     *
     * @param element the element to push
     */
    void push(T element);

    /**
     * Removes and returns the element at the top of the stack.
     *
     * @return the top element
     * @throws java.util.EmptyStackException if the stack is empty
     */
    T pop();

    /**
     * Returns the top element without removing it.
     *
     * @return the top element
     * @throws java.util.EmptyStackException if the stack is empty
     */
    T peek();

    /**
     * Returns whether the stack is empty.
     *
     * @return true if the stack contains no elements
     */
    boolean isEmpty();

    /**
     * Returns the number of elements in the stack.
     *
     * @return the element count
     */
    int size();
}
