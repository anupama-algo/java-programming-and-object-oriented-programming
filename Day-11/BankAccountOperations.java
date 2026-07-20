import java.util.Scanner;

class BankAccount {

    int accountNumber;
    String holderName;
    double balance;


    void assignData(int accountNumber, String holderName, double balance) {

        this.accountNumber = accountNumber;
        this.holderName = holderName;
        this.balance = balance;

    }


    void deposit(double amount) {

        if (amount > 0) {

            balance = balance + amount;

        } else {

            System.out.println("Invalid deposit amount.");

        }

    }


    void withdraw(double amount) {

        if (amount > 0 && amount <= balance) {

            balance = balance - amount;

        } else {

            System.out.println("Invalid withdrawal amount.");

        }

    }


    void displayAccount() {

        System.out.println("ACCOUNT SUMMARY");
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Holder: " + holderName);
        System.out.printf("Final Balance: Rs. %.2f\n", balance);

    }

}


class BankAccountOperations {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);


        BankAccount account1 = new BankAccount();
        BankAccount account2 = new BankAccount();


        int accountNumber;
        String holder;
        double openingBalance;
        double depositAmount;
        double withdrawalAmount;


        System.out.print("Account number: ");
        accountNumber = sc.nextInt();

        System.out.print("Holder: ");
        holder = sc.next();

        System.out.print("Opening balance: ");
        openingBalance = sc.nextDouble();


        while (openingBalance < 0) {

            System.out.print("Enter valid opening balance: ");
            openingBalance = sc.nextDouble();

        }


        account1.assignData(accountNumber, holder, openingBalance);


        System.out.print("Deposit: ");
        depositAmount = sc.nextDouble();

        account1.deposit(depositAmount);


        System.out.print("Withdrawal: ");
        withdrawalAmount = sc.nextDouble();

        account1.withdraw(withdrawalAmount);


        account2.assignData(1002, "Sample", 3000);


        System.out.println();

        account1.displayAccount();


        sc.close();

    }
}