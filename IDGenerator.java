package in.stl.staticdecay2;

import java.util.concurrent.atomic.AtomicInteger;

/**
 * A thread-safe utility class for generating unique integer IDs.
 * This is used to assign a unique identifier to each character upon creation.
 */
public final class IDGenerator {

    private static final AtomicInteger counter = new AtomicInteger(0);

    /**
     * Private constructor to prevent instantiation of this utility class.
     */
    private IDGenerator() {}

    /**
     * Generates and returns the next unique ID.
     *
     * @return A unique integer ID.
     */
    public static int nextID() {
        return counter.incrementAndGet();
    }
}
