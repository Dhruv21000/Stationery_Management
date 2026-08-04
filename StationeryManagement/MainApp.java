import java.util.Scanner;

public class MainApp {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Operations mca = new Operations();
        Bill bill = new Bill();

        while (true) {
            try {
                System.out.println("\n Stationery System ");
                System.out.println("1. Add Item");
                System.out.println("2. View Items");
                System.out.println("3. Update Item");
                System.out.println("4. Delete Item");
                System.out.println("5. Billing");
                System.out.println("6. Exit");

                System.out.print("Enter choice: ");
                int ch = sc.nextInt();

                switch (ch) {

                    case 1:
                        sc.nextLine();
                        System.out.print("Name: ");
                        String name = sc.nextLine();

                        System.out.print("Price: ");
                        double price = sc.nextDouble();

                        System.out.print("Quantity: ");
                        int qty = sc.nextInt();

                        mca.addItem(new Item(name, price, qty));
                        break;

                    case 2:
                        mca.viewItems();
                        break;

                    case 3:
                        System.out.print("Enter ID: ");
                        int id = sc.nextInt();

                        System.out.print("New Quantity: ");
                        int quantity = sc.nextInt();

                        mca.updateItem(id, quantity);
                        break;

                    case 4:
                        System.out.print("Enter ID: ");
                        int delete = sc.nextInt();
                        mca.deleteItem(delete);
                        break;

                    case 5:
                        bill.generateBill(sc, mca);
                        break;

                    case 6:
                        return;
                }

            } catch (Exception e) {
                System.out.println("Invalid input!");
                sc.nextLine();
            }
        }
    }
}

// javac -cp ".;mysql-connector-j-9.6.0.jar" *.java
//java -cp ".;mysql-connector-j-9.6.0.jar" MainApp
