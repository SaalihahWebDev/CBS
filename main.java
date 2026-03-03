import java.util.Scanner;

public class main {

    public static void main(String[] args) {

        boolean infiniteLoop = true;

        double[] accountBalances = new double[1000];
        String[] accountNames = new String[1000];

        int option;
        int size = 0; // starting index
        Scanner sc = new Scanner(System.in);

        while (infiniteLoop) {

            System.out.println("\n===== Codingal Banking Services =====");
            System.out.println("1 -> Add Customer");
            System.out.println("2 -> Change Customer Name");
            System.out.println("3 -> Check Account Balance");
            System.out.println("4 -> Update Account Balance");
            System.out.println("5 -> Summary of all Accounts");
            System.out.println("6 -> Quit");

            System.out.print("Enter your option: ");
            option = sc.nextInt();

            // OPTION 1 - ADD CUSTOMER
            if (option == 1) {

                sc.nextLine();
                System.out.print("Enter Customer Name: ");
                String name = sc.nextLine();

                System.out.print("Enter Opening Balance: ");
                double amt = sc.nextDouble();

                accountNames[size] = name;
                accountBalances[size] = amt;

                System.out.println("✅ Account Created Successfully!");
                System.out.println("Account Number is: " + size);

                size++;
            }

            // OPTION 2 - CHANGE NAME
            else if (option == 2) {

                System.out.print("Enter Account Number: ");
                int accountIndex = sc.nextInt();

                sc.nextLine();
                System.out.print("Enter New Name: ");
                String newName = sc.nextLine();

                accountNames[accountIndex] = newName;
                System.out.println("✅ Name Updated Successfully!");
            }

            // OPTION 3 - CHECK BALANCE
            else if (option == 3) {

                System.out.print("Enter Account Number: ");
                int accountIndex = sc.nextInt();

                System.out.println("Customer Name: "
                        + accountNames[accountIndex]);
                System.out.println("Balance: "
                        + accountBalances[accountIndex]);
            }

            // OPTION 4 - UPDATE BALANCE
            else if (option == 4) {

                System.out.print("Enter Account Number: ");
                int accountIndex = sc.nextInt();

                System.out.print("Enter Amount to Add: ");
                double amount = sc.nextDouble();

                accountBalances[accountIndex] += amount;

                System.out.println("✅ Balance Updated!");
                System.out.println("New Balance: "
                        + accountBalances[accountIndex]);
            }

            // OPTION 5 - SUMMARY
            else if (option == 5) {

                System.out.println("\n--- All Accounts ---");

                for (int i = 0; i < size; i++) {
                    System.out.println(
                            "Acc No: " + i +
                                    " | Name: " + accountNames[i] +
                                    " | Balance: " + accountBalances[i]);
                }
            }

            // OPTION 6 - EXIT
            else if (option == 6) {
                System.out.println("Thank You for Using Banking System!");
                infiniteLoop = false;
            }

            else {
                System.out.println("❌ Invalid Option");
            }
        }
    }
}
