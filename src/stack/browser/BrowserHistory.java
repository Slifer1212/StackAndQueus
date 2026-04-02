package stack.browser;



import stack.LinkedStack;
import stack.Stack;

import java.util.ArrayList;
import java.util.Collections;
import java.util.EmptyStackException;
import java.util.List;

/**
 * Service that models a web browser's navigation history using two stacks:
 * one for back-navigation and one for forward-navigation.
 *
 * <p>Follows SRP: exclusively manages navigation state.
 * The forward stack is cleared whenever the user visits a brand-new page,
 * mirroring real browser behaviour.
 */
public class BrowserHistory {

    private final Stack<Page> backStack;
    private final Stack<Page> forwardStack;
    private Page currentPage;

    public BrowserHistory() {
        this.backStack    = new LinkedStack<>();
        this.forwardStack = new LinkedStack<>();
    }

    // -------------------------------------------------------------------------
    // Public API
    // -------------------------------------------------------------------------

    /**
     * Navigates to a new page.
     * Pushes the current page to the back-stack and clears the forward-stack.
     *
     * @param url   destination URL
     * @param title human-readable title of the page
     */
    public void visit(String url, String title) {
        if (currentPage != null) {
            backStack.push(currentPage);
        }
        clearForwardStack();
        currentPage = new Page(url, title);
    }

    /**
     * Goes back to the previous page.
     *
     * @return the page navigated back to
     * @throws EmptyStackException if there is no previous page
     */
    public Page goBack() {
        if (backStack.isEmpty()) {
            throw new EmptyStackException();
        }
        if (currentPage != null) {
            forwardStack.push(currentPage);
        }
        currentPage = backStack.pop();
        return currentPage;
    }

    /**
     * Goes forward to the next page (only available after goBack).
     *
     * @return the page navigated forward to
     * @throws EmptyStackException if there is no forward page
     */
    public Page goForward() {
        if (forwardStack.isEmpty()) {
            throw new EmptyStackException();
        }
        if (currentPage != null) {
            backStack.push(currentPage);
        }
        currentPage = forwardStack.pop();
        return currentPage;
    }

    /**
     * Returns the currently displayed page, or {@code null} if no page has been visited.
     *
     * @return current {@link Page}
     */
    public Page getCurrentPage() {
        return currentPage;
    }

    /**
     * Returns whether back-navigation is possible.
     */
    public boolean canGoBack() {
        return !backStack.isEmpty();
    }

    /**
     * Returns whether forward-navigation is possible.
     */
    public boolean canGoForward() {
        return !forwardStack.isEmpty();
    }

    /**
     * Returns an ordered snapshot of the back-history (oldest → newest).
     * The list is a copy; mutations do not affect internal state.
     *
     * @return unmodifiable list of back-history pages
     */
    public List<Page> getBackHistory() {
        return snapshotStack(backStack, true);
    }

    /**
     * Returns an ordered snapshot of the forward-history (top → bottom).
     *
     * @return unmodifiable list of forward pages
     */
    public List<Page> getForwardHistory() {
        return snapshotStack(forwardStack, false);
    }

    // -------------------------------------------------------------------------
    // Private helpers
    // -------------------------------------------------------------------------

    private void clearForwardStack() {
        while (!forwardStack.isEmpty()) {
            forwardStack.pop();
        }
    }

    /**
     * Drains the source stack into a list, then restores every element.
     *
     * @param source  the stack to snapshot
     * @param reverse whether to reverse the result (oldest-first order)
     * @return unmodifiable list
     */
    private List<Page> snapshotStack(Stack<Page> source, boolean reverse) {
        List<Page> snapshot = new ArrayList<>();
        Stack<Page> temp = new LinkedStack<>();

        while (!source.isEmpty()) {
            Page p = source.pop();
            snapshot.add(p);
            temp.push(p);
        }
        // Restore original order
        while (!temp.isEmpty()) {
            source.push(temp.pop());
        }

        if (reverse) {
            Collections.reverse(snapshot);
        }
        return Collections.unmodifiableList(snapshot);
    }
}
