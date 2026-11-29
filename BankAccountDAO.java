import java.sql.*;

public class BankAccountDAO {

    public void insertAccount(BankAccount b) {

        String query = "INSERT INTO bank_accounts VALUES (?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            String type = "";

            if (b instanceof SavingsAccount) {
                type = "Savings";
            } else if (b instanceof CurrentAccount) {
                type = "Current";
            }

            ps.setInt(1, b.getAccountId());
            ps.setString(2, b.getCustomerName());
            ps.setString(3, type);
            ps.setDouble(4, b.getBalance());

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Account created successfully");
            }

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    public void searchAccount(int accountId) {

        String query = "SELECT * FROM bank_accounts WHERE account_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setInt(1, accountId);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                System.out.println("Account ID: " + rs.getInt("account_id"));
                System.out.println("Customer Name: " + rs.getString("customer_name"));
                System.out.println("Account Type: " + rs.getString("account_type"));
                System.out.println("Balance: " + rs.getDouble("balance"));

            } else {
                System.out.println("Account not found");
            }

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    public void deposit(int accountId, double amount) {

        if (amount <= 0) {
            System.out.println("Invalid deposit amount");
            return;
        }

        String query = "UPDATE bank_accounts SET balance = balance + ? WHERE account_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setDouble(1, amount);
            ps.setInt(2, accountId);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Amount deposited successfully");
            } else {
                System.out.println("Account not found");
            }

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    public void withdraw(int accountId, double amount) {

        if (amount <= 0) {
            System.out.println("Invalid withdrawal amount");
            return;
        }

        String query = "UPDATE bank_accounts SET balance = balance - ? WHERE account_id = ? AND balance >= ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setDouble(1, amount);
            ps.setInt(2, accountId);
            ps.setDouble(3, amount);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Amount withdrawn successfully");
            } else {
                System.out.println("Account not found or insufficient balance");
            }

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}