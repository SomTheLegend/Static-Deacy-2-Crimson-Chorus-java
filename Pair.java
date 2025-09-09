package in.stl.staticdecay2;

import java.util.Objects;

/**
 * A generic, immutable container for holding two related objects (a pair).
 *
 * @param <L> The type of the left object.
 * @param <R> The type of the right object.
 */
public class Pair<L, R> {

    private final L left;
    private final R right;

    /**
     * Constructs a new Pair.
     *
     * @param left  The left object.
     * @param right The right object.
     */
    public Pair(L left, R right) {
        this.left = left;
        this.right = right;
    }

    /**
     * Gets the left object from the pair.
     *
     * @return The left object.
     */
    public L getLeft() {
        return left;
    }

    /**
     * Gets the right object from the pair.
     *
     * @return The right object.
     */
    public R getRight() {
        return right;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Pair<?, ?> pair = (Pair<?, ?>) o;
        return Objects.equals(left, pair.left) &&
               Objects.equals(right, pair.right);
    }

    @Override
    public int hashCode() {
        return Objects.hash(left, right);
    }

    @Override
    public String toString() {
        return "Pair{" +
               "left=" + left +
               ", right=" + right +
               '}';
    }
}
