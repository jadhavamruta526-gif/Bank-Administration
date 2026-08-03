import java.util.ArrayList;
import java.util.Scanner;
import java.util.regex.Pattern;

// ---------------- USER CLASS ----------------
class User {
    String username;
    String password;
    String email;
    String mobile;

    User(String username, String password, String email, String mobile) {
        this.username = username;
        this.password = password;
        this.email = email;
        this.mobile = mobile;
    }
}

// ---------------- ACCOUNT CLASS ----------------
class Account {
    String holder;
    int accNo;
    String type;
    double balance;

    Account(String holder, int accNo, String type, double balance) {
        this.holder = holder;
        this.accNo = accNo;
        this.type = type;
        this.balance = balance;
    }

    public int getAccNo() {
        return accNo;
    }

    public void deposit(double amount) {
        balance = balance + amount;
        System.out.println("Deposit Successful!");
        System.out.println("Current Balance : " + balance);
    }

    public void withdraw(double amount) {
        if (amount > balance) {
            System.out.println("Insufficient Balance!");
        } else {
            balance = balance - amount;
            System.out.println("Withdrawal Successful!");
            System.out.println("Current Balance : " + balance);
        }
    }

    public void display() {
        System.out.println("\n----------------------------");
        System.out.println("Account Holder : " + holder);
        System.out.println("Account Number : " + accNo);
        System.out.println("Account Type   : " + type);
        System.out.println("Balance        : " + balance);
        System.out.println("----------------------------");
    }
}

// ---------------- MAIN CLASS ----------------
public class BankAdministrationSystem {

    static Scanner sc = new Scanner(System.in);

    static ArrayList<User> users = new ArrayList<>();
    static ArrayList<Account> accounts = new ArrayList<>();

    // ---------------- PASSWORD VALIDATION ----------------
    static boolean validatePassword(String password) {

        if (password.length() < 8) {
            return false;
        }

        String special = ".*[!@#$%^&*(),.?\":{}|<>].*";
        return Pattern.matches(special, password);
    }

    // ---------------- EMAIL VALIDATION ----------------
    static boolean validateEmail(String email) {

        return email.endsWith("@gmail.com");
    }

    // ---------------- MOBILE VALIDATION ----------------
    static boolean validateMobile(String mobile) {

        if (mobile.length() != 10) {
            return false;
        }

        for (int i = 0; i < mobile.length(); i++) {

            if (!Character.isDigit(mobile.charAt(i))) {
                return false;
            }
        }

        return true;
    }

    // ---------------- SIGNUP ----------------
    static void signup() {

        sc.nextLine();

        System.out.print("Enter Username : ");
        String username = sc.nextLine();

        for (User u : users) {

            if (u.username.equals(username)) {
                System.out.println("Username already exists!");
                return;
            }
        }

        String password;

        while (true) {

            System.out.print("Enter Password (Minimum 8 characters and 1 special symbol) : ");
            password = sc.next();

            if (validatePassword(password)) {
                break;
            }

            System.out.println("Invalid Password!");
        }

        String email;

        while (true) {

            System.out.print("Enter Email : ");
            email = sc.next();

            if (validateEmail(email)) {
                break;
            }

            System.out.println("Invalid Email!");
        }

        String mobile;

        while (true) {

            System.out.print("Enter Mobile Number : ");
            mobile = sc.next();

            if (validateMobile(mobile)) {
                break;
            }

            System.out.println("Invalid Mobile Number!");
        }

        users.add(new User(username, password, email, mobile));

        System.out.println("Signup Successful!");
    }

    // ---------------- LOGIN ----------------
    static User login() {

        sc.nextLine();

        System.out.print("Enter Username : ");
        String username = sc.nextLine();

        System.out.print("Enter Password : ");
        String password = sc.next();

        for (User u : users) {

            if (u.username.equals(username) &&
                    u.password.equals(password)) {

                System.out.println("Login Successful!");
                System.out.println("Welcome " + u.username);

                return u;
            }
        }

        System.out.println("Invalid Username or Password!");

        return null;
    }
        // ---------------- FORGOT PASSWORD ----------------
    static void forgotPassword() {

        sc.nextLine();

        System.out.print("Enter Username or Email : ");
        String input = sc.nextLine();

        for (User u : users) {

            if (u.username.equals(input) || u.email.equals(input)) {

                String newPassword;

                while (true) {

                    System.out.print("Enter New Password : ");
                    newPassword = sc.next();

                    if (validatePassword(newPassword)) {
                        break;
                    }

                    System.out.println("Password must contain at least 8 characters and one special symbol.");
                }

                u.password = newPassword;

                System.out.println("Password Reset Successfully!");
                return;
            }
        }

        System.out.println("User Not Found!");
    }

    // ---------------- CREATE ACCOUNT ----------------
    static void createAccount(String holder) {

        System.out.print("Enter Account Number : ");
        int accNo = sc.nextInt();

        // Check duplicate account number
        for (Account a : accounts) {

            if (a.getAccNo() == accNo) {
                System.out.println("Account Number Already Exists!");
                return;
            }
        }

        System.out.print("Enter Account Type (Saving/Current) : ");
        String type = sc.next();

        System.out.print("Enter Initial Balance : ");
        double balance = sc.nextDouble();

        Account account = new Account(holder, accNo, type, balance);

        accounts.add(account);

        System.out.println("Account Created Successfully!");
    }

    // ---------------- DEPOSIT MONEY ----------------
    static void depositMoney() {

        System.out.print("Enter Account Number : ");
        int accNo = sc.nextInt();

        System.out.print("Enter Amount : ");
        double amount = sc.nextDouble();

        for (Account a : accounts) {

            if (a.getAccNo() == accNo) {

                a.deposit(amount);
                return;
            }
        }

        System.out.println("Account Not Found!");
    }

    // ---------------- WITHDRAW MONEY ----------------
    static void withdrawMoney() {

        System.out.print("Enter Account Number : ");
        int accNo = sc.nextInt();

        System.out.print("Enter Amount : ");
        double amount = sc.nextDouble();

        for (Account a : accounts) {

            if (a.getAccNo() == accNo) {

                a.withdraw(amount);
                return;
            }
        }

        System.out.println("Account Not Found!");
    }

    // ---------------- BALANCE ENQUIRY ----------------
    static void balanceEnquiry() {

        System.out.print("Enter Account Number : ");
        int accNo = sc.nextInt();

        for (Account a : accounts) {

            if (a.getAccNo() == accNo) {

                a.display();
                return;
            }
        }

        System.out.println("Account Not Found!");
    }
    // ---------------- MAIN METHOD ----------------
public static void main(String[] args) {

    int choice;
    User currentUser = null;

    do {
        System.out.println("\n===== Secure Bank Administration System =====");
        System.out.println("1. Signup");
        System.out.println("2. Login");
        System.out.println("3. Forgot Password");
        System.out.println("4. Exit");
        System.out.print("Enter Choice : ");
        choice = sc.nextInt();

        switch (choice) {

            case 1:
                signup();
                break;

            case 2:

                currentUser = login();

                if (currentUser != null) {

                    int option;

                    do {

                        System.out.println("\n===== Banking Menu =====");
                        System.out.println("1. Create Account");
                        System.out.println("2. Deposit");
                        System.out.println("3. Withdraw");
                        System.out.println("4. Balance Enquiry");
                        System.out.println("5. Logout");
                        System.out.print("Enter Choice : ");

                        option = sc.nextInt();

                        switch (option) {

                            case 1:
                                createAccount(currentUser.username);
                                break;

                            case 2:
                                depositMoney();
                                break;

                            case 3:
                                withdrawMoney();
                                break;

                            case 4:
                                balanceEnquiry();
                                break;

                            case 5:
                                System.out.println("Logged Out Successfully!");
                                break;

                            default:
                                System.out.println("Invalid Choice!");
                        }

                    } while (option != 5);
                }

                break;

            case 3:
                forgotPassword();
                break;

            case 4:
                System.out.println("Thank You For Using Secure Bank Administration System!");
                break;

            default:
                System.out.println("Invalid Choice!");
        }

    } while (choice != 4);

    sc.close();
}
}