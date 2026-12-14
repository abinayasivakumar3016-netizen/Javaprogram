import java.util.Arrays;
import java.util.List;

public class FixedViewMutationGuardrail {

    public static List<String> resetShiftRoster(
            String[] roster, String defaultRole) {

        Arrays.fill(roster, defaultRole);

        return Arrays.asList(roster);
    }

    public static void main(String[] args) {

        String[] roster = {"MANAGER", "CASHIER", "WORKER"};

        List<String> shiftList = resetShiftRoster(roster, "OPEN");

        System.out.println("After Reset: " + shiftList);

        // Modify an element in the list
        shiftList.set(1, "CASHIER");

        System.out.println("After Modification: " + shiftList);

        // Check whether the original array is updated
        System.out.println("Original Array: " + Arrays.toString(roster));

        // Try adding a new element
        try {
            shiftList.add("MANAGER");
        } catch (UnsupportedOperationException e) {
            System.out.println("Add operation is not allowed!");
        }
    }
}