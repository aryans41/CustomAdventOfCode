import java.io.File;
import java.util.Scanner;

public class HotelExpenseCalculator {
    public static void main(String[] args) throws Exception {
        File file = new File("inputs.txt");
        Scanner sc = new Scanner(file);

        int customerNumber = 1;
        int grandTotal = 0;

        while (sc.hasNextLine()) {
            String input = sc.nextLine().trim();

            // Parse input
            String roomType = input.substring(0, 1);    // S or N
            String parkView = input.substring(1, 2);    // Y or N
            String tree = input.substring(2, 3);        // Y or N
            String guestType = input.substring(3, 4);   // * or .
            int nights = Integer.parseInt(input.substring(4, 6));
            int extraExpenses = Integer.parseInt(input.substring(6, 10));

            //Room cost × nights
            int roomCost;
            if (roomType.equals("S")) {
                roomCost = 5000;
            } else {
                roomCost = 3000;
            }
            int total = roomCost * nights;

            //Add extra expenses ONLY for non-VIP
            if (!guestType.equals("*")) {
                total += extraExpenses;
            }

            //Add one-time charges for view and tree (for everyone)
            if (parkView.equals("Y")) {
                total += 2000;
            }
            if (tree.equals("Y")) {
                total += 500;
            }

            System.out.println("Total expense for customer " + customerNumber + ": $" + total);

            grandTotal += total;
            customerNumber++;
        }

        sc.close();
        System.out.println("Grand total expenses for all customers: $" + grandTotal);
    }
}