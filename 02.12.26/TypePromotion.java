class TypePromotion {

    static void showType(Object o) {
        System.out.println("Result Type: " + o.getClass().getSimpleName());
    }

    public static void main(String[] args) {

        // 1. Byte + Byte = int

        byte a = 10;
        byte b = 20;

        var result1 = a + b;

        System.out.println("Byte + Byte = " + result1);
        showType(result1);


        // 2. Char + Int = int

        char ch = 'A';
        int num = 10;

        var result2 = ch + num;

        System.out.println("\nChar + Int = " + result2);
        showType(result2);


        // 3. Compound Assignment

        int x = 10;

        x *= 2.5;

        System.out.println("\nCompound Assignment x *= 2.5");
        System.out.println("Result = " + x);
        showType(x);


        // 4. Integer Division vs Floating Division

        int p = 5;
        int q = 2;

        var result3 = p / q;
        var result4 = (double) p / q;

        System.out.println("\nInteger Division = " + result3);
        showType(result3);

        System.out.println("Floating Division = " + result4);
        showType(result4);


        // 5. Int to Float Precision Loss

        int value = 16777217;

        float f = value;

        System.out.println("\nOriginal Integer = " + value);
        System.out.println("Converted Float = " + f);

        showType(f);
    }
}