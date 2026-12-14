import java.util.Arrays;

public class SheetIntegrity {

    // Check structural and value equality
    public static boolean areSheetsEqual(Object[][] a, Object[][] b) {
        return Arrays.deepEquals(a, b);
    }

    // Generate sheet digest
    public static int sheetDigest(Object[][] grid) {
        return Arrays.deepHashCode(grid);
    }

    public static void main(String[] args) {

        Object[][] sheet1 = {
            {"Name", "Age", "Salary"},
            {"John", 25, 25000.50},
            {"Alice", 30, 35000.75},
            {new Object[]{"Math", 90}, "Pass"}
        };

        Object[][] sheet2 = {
            {"Name", "Age", "Salary"},
            {"John", 25, 25000.50},
            {"Alice", 30, 35000.75},
            {new Object[]{"Math", 90}, "Pass"}
        };

        // Check equality
        boolean result = areSheetsEqual(sheet1, sheet2);

        System.out.println("Sheets are equal: " + result);

        // Generate digests
        int digest1 = sheetDigest(sheet1);
        int digest2 = sheetDigest(sheet2);

        System.out.println("Sheet 1 Digest: " + digest1);
        System.out.println("Sheet 2 Digest: " + digest2);

        // Verify digest equality
        System.out.println("Digests are equal: " + (digest1 == digest2));
    }
}