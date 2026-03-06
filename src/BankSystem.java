import java.util.*;
import java.io.*;

public class BankSystem {

    static Queue<Customer> queue = new LinkedList<>();
    static Scanner sc = new Scanner(System.in);
    static final String CUSTOMER_FILE = "../data/customers.txt";
    static final String LOAN_FILE = "../data/loans.txt";
    static final String FD_FILE = "../data/fd.txt";
    static final String SIP_FILE = "../data/sip.txt";
    static final String ADMIN_USER = "admin";
    static final String ADMIN_PASS = "1234";

    // ADMIN LOGIN
    public static boolean adminLogin() {

        System.out.println("===== ADMIN LOGIN =====");

        System.out.print("Username: ");
        String user = sc.next();

        System.out.print("Password: ");
        String pass = sc.next();

        if (user.equals(ADMIN_USER) && pass.equals(ADMIN_PASS)) {
            System.out.println("Login Successful\n");
            return true;
        } else {
            System.out.println("Invalid Login\n");
            return false;
        }
    }

    // ADD CUSTOMER
    public static void addCustomer() {

        System.out.print("Customer ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.print("Customer Name: ");
        String name = sc.nextLine();

        System.out.print("Initial Balance: ");
        double balance = sc.nextDouble();

        Customer c = new Customer(id, name, balance);
        queue.add(c);

        saveCustomer(c);

        System.out.println("Customer added successfully\n");
    }

    // SAVE CUSTOMER TO FILE
    public static void saveCustomer(Customer c) {

        try {
            FileWriter fw = new FileWriter(CUSTOMER_FILE, true);
            fw.write(c.id + "," + c.name + "," + c.balance + "\n");
            fw.close();
        } catch (IOException e) {
            System.out.println("Error saving customer");
        }
    }

    // SHOW ALL CUSTOMERS FROM FILE
    public static void showCustomers() {

        try {
            BufferedReader br = new BufferedReader(new FileReader(CUSTOMER_FILE));
            String line;

            System.out.println("\n----- CUSTOMER DATABASE -----");

            while ((line = br.readLine()) != null) {

                String data[] = line.split(",");

                System.out.println("ID: " + data[0] +
                        "  Name: " + data[1] +
                        "  Balance: " + data[2]);
            }

            br.close();
        } catch (Exception e) {
            System.out.println("No records found");
        }

        System.out.println();
    }

    // LOAN SERVICE
    public static void applyLoan(Customer c) {

        System.out.print("Enter Loan Amount: ");
        double loan = sc.nextDouble();

        try {
            FileWriter fw = new FileWriter(LOAN_FILE, true);
            fw.write(c.id + "," + c.name + "," + loan + "\n");
            fw.close();

            System.out.println("Loan application submitted\n");
        } catch (IOException e) {
            System.out.println("Loan file error");
        }
    }

    // FIXED DEPOSIT
    public static void createFD(Customer c) {

        System.out.print("FD Amount: ");
        double amount = sc.nextDouble();

        System.out.print("FD Years: ");
        int years = sc.nextInt();

        double maturity = amount * Math.pow(1.06, years);

        try {
            FileWriter fw = new FileWriter(FD_FILE, true);
            fw.write(c.id + "," + c.name + "," + amount + "," + years + "\n");
            fw.close();

            System.out.println("FD Created. Maturity Amount: " + maturity + "\n");
        } catch (IOException e) {
            System.out.println("FD file error");
        }
    }

    // SIP INVESTMENT
    public static void createSIP(Customer c) {

        System.out.print("Monthly SIP Amount: ");
        double amount = sc.nextDouble();

        System.out.print("Months: ");
        int months = sc.nextInt();

        double total = amount * months;

        try {
            FileWriter fw = new FileWriter(SIP_FILE, true);
            fw.write(c.id + "," + c.name + "," + amount + "," + months + "\n");
            fw.close();

            System.out.println("SIP Started. Total Investment: " + total + "\n");
        } catch (IOException e) {
            System.out.println("SIP file error");
        }
    }

    // SERVE CUSTOMER
    public static void serveCustomer() {

        if (queue.isEmpty()) {
            System.out.println("Queue Empty\n");
            return;
        }

        Customer c = queue.poll();

        System.out.println("\nServing Customer: " + c.name);

        System.out.println("1 Deposit");
        System.out.println("2 Withdraw");
        System.out.println("3 Balance Check");
        System.out.println("4 Loan");
        System.out.println("5 Fixed Deposit");
        System.out.println("6 SIP Investment");

        System.out.print("Choose Service: ");
        int ch = sc.nextInt();

        switch (ch) {

            case 1:
                System.out.print("Amount: ");
                double dep = sc.nextDouble();

                c.balance += dep;

                updateCustomerBalance(c);

                System.out.println("Deposit Successful. Balance: " + c.balance);
                break;
            case 2:
                System.out.print("Amount: ");
                double wit = sc.nextDouble();

                if (wit <= c.balance) {

                    c.balance -= wit;

                    updateCustomerBalance(c);

                    System.out.println("Withdraw Successful. Balance: " + c.balance);
                } else {
                    System.out.println("Insufficient Balance");
                }
                break;
            case 3:
                System.out.println("Current Balance: " + c.balance);
                break;

            case 4:
                applyLoan(c);
                break;

            case 5:
                createFD(c);
                break;

            case 6:
                createSIP(c);
                break;

            default:
                System.out.println("Invalid Service");
        }

        System.out.println();
    }

    // DISPLAY QUEUE
    public static void displayQueue() {

        if (queue.isEmpty()) {
            System.out.println("Queue Empty\n");
            return;
        }

        System.out.println("\nCustomers Waiting in Queue:");

        for (Customer c : queue) {
            System.out.println(c.id + " - " + c.name);
        }

        System.out.println();
    }public static void updateCustomerBalance(Customer c) {
    try {

        BufferedReader br = new BufferedReader(new FileReader(CUSTOMER_FILE));
        String line;
        String data = "";

        while((line = br.readLine()) != null){

            String parts[] = line.split(",");

            int id = Integer.parseInt(parts[0]);

            if(id == c.id){
                data += c.id + "," + c.name + "," + c.balance + "\n";
            }
            else{
                data += line + "\n";
            }
        }

        br.close();

        FileWriter fw = new FileWriter(CUSTOMER_FILE,false);
        fw.write(data);
        fw.close();

    }
    catch(Exception e){
        System.out.println("File update error");
    }
}    public static void main(String args[]) {

        if (!adminLogin())
            return;

        while (true) {

            System.out.println("===== BANK MANAGEMENT SYSTEM =====");

            System.out.println("1 Add Customer");
            System.out.println("2 Serve Customer");
            System.out.println("3 Display Queue");
            System.out.println("4 Show Customers");
            System.out.println("5 Exit");

            System.out.print("Enter Choice: ");
            int ch = sc.nextInt();

            switch (ch) {

                case 1:
                    addCustomer();
                    break;

                case 2:
                    serveCustomer();
                    break;

                case 3:
                    displayQueue();
                    break;

                case 4:
                    showCustomers();
                    break;

                case 5:
                    System.out.println("Exiting System...");
                    System.exit(0);
                    break;

                default:
                    System.out.println("Invalid choice\n");
            }
        }
    }
}