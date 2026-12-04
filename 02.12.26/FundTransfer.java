class FundTransfer {
    void transfer(long account_no, double amount) {
        System.out.println("NEFT Transfer");
        System.out.println("Account No: " + account_no);
        System.out.println("Amount: " + amount);
        System.out.println("Transaction Fee: 0");
    }
    void transfer(String upi_id, double amount) {
        System.out.println("UPI Transfer");
        if (amount > 100000) {
            System.out.println("Transfer rejected: Maximum limit is 1 lakh");
        } else {
            System.out.println("UPI ID: " + upi_id);
            System.out.println("Amount: " + amount);
        }
    }
    void transfer(long account_no, double amount, boolean is_immediate) {
        if (is_immediate) {
            double fee = 5 + (5 * 18 / 100.0);
            double total = amount + fee;

            System.out.println("IMPS Transfer");
            System.out.println("Account No: " + account_no);
            System.out.println("Amount: " + amount);
            System.out.println("Transaction Fee: " + fee);
            System.out.println("Total Deduction: " + total);
        } else {
            transfer(account_no, amount);
        }
    }
    void transfer(String mobile_no, int amount) {
        System.out.println("Mobile Wallet Transfer");
        System.out.println("Mobile No: " + mobile_no);
        System.out.println("Amount: " + amount);
    }
    
    public static void main(String[] args) {
        FundTransfer f = new FundTransfer();

        f.transfer(123456789L, 5000.0);
        f.transfer("user@upi", 50000.0);
        f.transfer(987654321L, 10000.0, true);
        f.transfer("9876543210", 2000);
    }
}