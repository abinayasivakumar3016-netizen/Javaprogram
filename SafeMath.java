class SafeMath {

    static long add(int a, int b) {

        long result = (long) a + b;

        System.out.println("Addition: " + result);

        return result;
    }

    static long multiply(int a, int b) {

        long result = (long) a * b;

        System.out.println("Multiplication: " + result);

        return result;
    }

    static byte toByte(int value) {

        if (value < Byte.MIN_VALUE || value > Byte.MAX_VALUE) {
            throw new ArithmeticException(
                    "Overflow: Value cannot fit in byte");
        }

        return (byte) value;
    }

    public static void main(String[] args) {

        System.out.println("Addition Test:");
        add(Integer.MAX_VALUE, 1);

        System.out.println("\nMultiplication Test:");
        multiply(100000, 100000);

        System.out.println("\nByte Conversion Test:");

        try {
            System.out.println(toByte(200));
        }
        catch (ArithmeticException e) {
            System.out.println(e.getMessage());
        }
    }
}