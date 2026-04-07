import java.io.*;
import java.util.*;

// Custom Exception
class BankingException extends Exception {
    public BankingException(String msg) {
        super(msg);
    }
}

// Customer Class
class Customer {
    int id;
    String name;
    double balance;

    Customer(int id, String name, double balance) {
        this.id = id;
        this.name = name;
        this.balance = balance;
    }

    public String toString() {
        return id + "," + name + "," + balance;
    }
}

public class BankingSystem {

    static String FILE = "customers.txt";

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n1. Create Account");
            System.out.println("2. Display Accounts");
            System.out.println("3. Withdraw");
            System.out.println("4. Exit");
            System.out.print("Enter choice: ");

            int ch = sc.nextInt();

            try {
                if (ch == 1)
                    createAccount(sc);
                else if (ch == 2)
                    displayAccounts();
                else if (ch == 3)
                    withdraw(sc);
                else if (ch == 4)
                    break;
                else
                    System.out.println("Invalid choice!");

            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }

    // Create Account
    static void createAccount(Scanner sc) throws Exception {

        System.out.print("Enter ID (1-20): ");
        int id = sc.nextInt();

        if (id < 1 || id > 20)
            throw new BankingException("Invalid ID!");

        System.out.print("Enter Name: ");
        String name = sc.next();

        System.out.print("Enter Amount: ");
        double amt = sc.nextDouble();

        if (amt < 1000)
            throw new BankingException("Minimum 1000 required!");

        if (amt < 0)
            throw new BankingException("Amount cannot be negative!");

        BufferedWriter bw = new BufferedWriter(new FileWriter(FILE, true));
        bw.write(id + "," + name + "," + amt);
        bw.newLine();
        bw.close();

        System.out.println("Account Created!");
    }

    // Display Accounts
    static void displayAccounts() throws Exception {

        File file = new File(FILE);

        if (!file.exists()) {
            System.out.println("No data found.");
            return;
        }

        BufferedReader br = new BufferedReader(new FileReader(file));

        String line;
        System.out.println("\nID\tName\tBalance");

        while ((line = br.readLine()) != null) {
            String data[] = line.split(",");
            System.out.println(data[0] + "\t" + data[1] + "\t" + data[2]);
        }

        br.close();
    }

    // Withdraw Amount
    static void withdraw(Scanner sc) throws Exception {

        System.out.print("Enter ID: ");
        int id = sc.nextInt();

        System.out.print("Enter amount to withdraw: ");
        double wamt = sc.nextDouble();

        if (wamt <= 0)
            throw new BankingException("Invalid amount!");

        File file = new File(FILE);
        if (!file.exists()) {
            System.out.println("No data found.");
            return;
        }

        BufferedReader br = new BufferedReader(new FileReader(file));
        List<String> list = new ArrayList<>();

        String line;
        boolean found = false;

        while ((line = br.readLine()) != null) {
            String data[] = line.split(",");

            int cid = Integer.parseInt(data[0]);
            double bal = Double.parseDouble(data[2]);

            if (cid == id) {
                found = true;

                if (wamt > bal)
                    throw new BankingException("Insufficient balance!");

                bal -= wamt;
                line = cid + "," + data[1] + "," + bal;

                System.out.println("Withdraw successful! New Balance: " + bal);
            }

            list.add(line);
        }

        br.close();

        if (!found) {
            System.out.println("Customer not found.");
            return;
        }

        BufferedWriter bw = new BufferedWriter(new FileWriter(FILE));

        for (String l : list) {
            bw.write(l);
            bw.newLine();
        }

        bw.close();
    }
}