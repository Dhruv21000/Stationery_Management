import java.util.*;

public class Bill {

    public void generateBill(Scanner sc, Operations mca) {

        double total = 0;
        System.out.println("\nBilling");

        while (true) {
            System.out.print("Enter Item ID and enter 0 to exit ");
            int id = sc.nextInt();

            if (id == 0)
                break;

            Item item = mca.getItemById(id);

            if (item == null) {
                System.out.println("Item not found!");
                continue;
            }

            System.out.print("Enter quantity: ");
            int qty = sc.nextInt();

            if (qty > item.quantity) {
                System.out.println("Not enough stock!");
                continue;
            }

            double cost = item.price * qty;
            total += cost;

            mca.updateItem(id, item.quantity - qty);
            System.out.println(item.name + " x " + qty + " = " + cost);
        }

        System.out.println("Total Amount = " + total);

    }
}
