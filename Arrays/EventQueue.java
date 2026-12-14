import java.util.Arrays;

public class EventQueue {

    public static String[] growQueue(String[] current, int newCapacity) {

        if (newCapacity < current.length) {
            throw new IllegalArgumentException(
                "New capacity cannot be smaller than current capacity"
            );
        }

        return Arrays.copyOf(current, newCapacity);
    }

    public static void main(String[] args) {

        String[] current = {"Event1", "Event2", "Event3"};

        System.out.println("Original Queue:");
        System.out.println(Arrays.toString(current));

        // Double the capacity
        String[] expanded = growQueue(current, current.length * 2);

        System.out.println("Expanded Queue:");
        System.out.println(Arrays.toString(expanded));

        System.out.println("New Capacity: " + expanded.length);
    }
}