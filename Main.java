public class Main {

    public static void main(String[] args) {

        BankAccountDAO dao = new BankAccountDAO();

        SavingsAccount s1 = new SavingsAccount(101, "Hari", 50000);
        CurrentAccount c1 = new CurrentAccount(102, "Rahul", 100000);

        System.out.println("========== CREATE ACCOUNTS ==========");

        dao.insertAccount(s1);
        dao.insertAccount(c1);

        System.out.println("\n========== ACCOUNT DETAILS ==========");

        dao.searchAccount(101);
        dao.searchAccount(102);

        System.out.println("\n========== DEPOSIT ==========");

        dao.deposit(101, 10000);

        System.out.println("\n========== WITHDRAW ==========");

        dao.withdraw(102, 20000);

        System.out.println("\n========== UPDATED DETAILS ==========");

        dao.searchAccount(101);
        dao.searchAccount(102);

        System.out.println("\n========== CALCULATE INTEREST ==========");

        System.out.println("Savings Interest: " + s1.calculateInterest());
        System.out.println("Current Interest: " + c1.calculateInterest());
    }
}