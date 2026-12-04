class Billing {

    static long toPaise(String rupees) {
        String[] parts = rupees.split("\\.");

        long whole = Long.parseLong(parts[0]);

        long decimal = 0;

        if (parts.length > 1) {
            String p = parts[1];

            if (p.length() == 1)
                p += "0";

            decimal = Long.parseLong(p);
        }

        return whole * 100 + decimal;
    }

    static long applyDiscount(long paise, int percent) {
        return (paise * (100 - percent) + 50) / 100;
    }

    static long addGst(long paise, int rate) {
        return (paise * (100 + rate) + 50) / 100;
    }

    static String format(long paise) {
        return String.format("Rs. %d.%02d",
                paise / 100, paise % 100);
    }

    public static void main(String[] args) {

        long a = toPaise("0.10");
        long b = toPaise("0.20");

        long sum = a + b;

        System.out.println("0.10 + 0.20 = " + format(sum));

        long item1 = toPaise("100.00");
        long item2 = toPaise("200.00");
        long item3 = toPaise("300.00");

        long total = item1 + item2 + item3;

        System.out.println("Original Total: " + format(total));

        long discount = applyDiscount(total, 12);

        System.out.println("After 12% Discount: " + format(discount));

        long finalAmount = addGst(discount, 18);

        System.out.println("After 18% GST: " + format(finalAmount));
    }
}