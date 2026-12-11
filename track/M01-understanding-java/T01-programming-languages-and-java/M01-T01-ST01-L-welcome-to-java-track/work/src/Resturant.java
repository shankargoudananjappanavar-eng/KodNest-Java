
import java.util.Scanner;

class Restaurant {

    String customerName;

    void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    void displayCustomer() {
        System.out.println("Customer Name: " + customerName);
    }

    // One item bill
    void calculateBill(int price1) {
        System.out.println("One item bill: " + price1);
    }

    // Two items bill
    void calculateBill(int price1, int price2) {
        int total = price1 + price2;
        System.out.println("Two items bill: " + total);
    }

    // Three items bill
    void calculateBill(int price1, int price2, int price3) {
        int total = price1 + price2 + price3;
        System.out.println("Three items bill: " + total);
    }

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        Restaurant r = new Restaurant();

        System.out.print("Enter customer name: ");
        String name = scanner.nextLine();

        System.out.print("Enter first item price: ");
        int price1 = scanner.nextInt();

        System.out.print("Enter second item price: ");
        int price2 = scanner.nextInt();

        System.out.print("Enter third item price: ");
        int price3 = scanner.nextInt();

        r.setCustomerName(name);
        r.displayCustomer();

        r.calculateBill(price1);
        r.calculateBill(price1, price2);
        r.calculateBill(price1, price2, price3);

        scanner.close();
    }
}
