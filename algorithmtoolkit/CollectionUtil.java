package algorithmtoolkit;

import java.util.LinkedList;
import java.util.NoSuchElementException;

/**
 * Generic Stack and Queue utilities using LinkedList.
 */
public class CollectionUtil {

    // ------------------ STACK ------------------

    /**
     * Pushes an element onto a stack.
     */
    public static <T> void push(LinkedList<T> stack, T value) {
        stack.addFirst(value);
    }

    /**
     * Pops an element from a stack.
     */
    public static <T> T pop(LinkedList<T> stack) {
        if (stack.isEmpty()) throw new NoSuchElementException("Stack empty");
        return stack.removeFirst();
    }

    /**
     * Peeks top of stack.
     */
    public static <T> T peek(LinkedList<T> stack) {
        if (stack.isEmpty()) throw new NoSuchElementException("Stack empty");
        return stack.getFirst();
    }

    // ------------------ QUEUE ------------------

    /**
     * Enqueues an element.
     */
    public static <T> void enqueue(LinkedList<T> queue, T value) {
        queue.addLast(value);
    }

    /**
     * Dequeues an element.
     */
    public static <T> T dequeue(LinkedList<T> queue) {
        if (queue.isEmpty()) throw new NoSuchElementException("Queue empty");
        return queue.removeFirst();
    }

    /**
     * Gets front of queue.
     */
    public static <T> T front(LinkedList<T> queue) {
        if (queue.isEmpty()) throw new NoSuchElementException("Queue empty");
        return queue.getFirst();
    }
}
