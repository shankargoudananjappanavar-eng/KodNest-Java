class BankAccount {
    String aName;
    int aNumber;
    double balance;

    void displayDetails() {
        System.out.println("Account Name: " + aName);
        System.out.println("Accont Number: " + aNumber);
        System.out.println("Balance: " + balance);

    }

    public static void main(String[] args) {
        BankAccount b = new BankAccount();
        b.aName = "KVGB";
        b.aNumber = 123;
        b.balance = 9999;
        b.displayDetails();

    }

}