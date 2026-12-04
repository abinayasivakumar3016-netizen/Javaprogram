class BitwiseOperators {
    public static void main(String[] args) {

        int a = 5;
        int b = 3;

        System.out.println("Left Shift (a << 1): " + (a << 1));

        System.out.println("Right Shift (a >> 1): " + (a >> 1));

        System.out.println("OR Operation (a | b): " + (a | b));

        System.out.println("Left Shift OR (a << 1) | b: " + ((a << 1) | b));

        System.out.println("Right Shift OR (a >> 1) | b: " + ((a >> 1) | b));
    }
}