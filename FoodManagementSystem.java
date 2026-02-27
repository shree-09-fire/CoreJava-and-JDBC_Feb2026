package mini_project;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Scanner;

public class FoodManagementSystem {

    static final String URL = "jdbc:mysql://localhost:3308/foodmanagementsystem";
    static final String USER = "root";
    static final String PASSWORD = "root";  // change if needed

    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection(URL, USER, PASSWORD);

            while (true) {
                System.out.println("\n===== FOOD MANAGEMENT SYSTEM =====");
                System.out.println("1. Register Admin");
                System.out.println("2. Login");
                System.out.println("3. Exit");
                System.out.print("Enter choice: ");

                int choice = sc.nextInt();

                switch (choice) {
                    case 1:
                        registerAdmin(con);
                        break;
                    case 2:
                        if (loginAdmin(con)) {
                            adminMenu(con);
                        } else {
                            System.out.println("Invalid Login!");
                        }
                        break;
                    case 3:
                        System.out.println("Exiting...");
                        con.close();
                        System.exit(0);
                    default:
                        System.out.println("Invalid choice!");
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // ================= ADMIN REGISTRATION =================

    static void registerAdmin(Connection con) throws SQLException {
        sc.nextLine();

        System.out.print("Enter Username: ");
        String username = sc.nextLine();

        System.out.print("Enter Password: ");
        String password = sc.nextLine();

        System.out.print("Enter Email: ");
        String email = sc.nextLine();

        String query = "INSERT INTO admin (Username, Password, Email) VALUES (?, ?, ?)";
        PreparedStatement pst = con.prepareStatement(query);

        pst.setString(1, username);
        pst.setString(2, password);
        pst.setString(3, email);

        pst.executeUpdate();
        System.out.println("Admin Registered Successfully!");
    }

    // ================= ADMIN LOGIN =================

    static boolean loginAdmin(Connection con) throws SQLException {
        sc.nextLine();

        System.out.print("Enter Username: ");
        String username = sc.nextLine();

        System.out.print("Enter Password: ");
        String password = sc.nextLine();

        String query = "SELECT * FROM Admin WHERE Username=? AND Password=?";
        PreparedStatement pst = con.prepareStatement(query);

        pst.setString(1, username);
        pst.setString(2, password);

        ResultSet rs = pst.executeQuery();

        return rs.next();
    }

    // ================= ADMIN MENU =================

    static void adminMenu(Connection con) throws SQLException {
        while (true) {
            System.out.println("\n===== ADMIN MENU =====");
            System.out.println("1. Add Food Item");
            System.out.println("2. View Food Items");
            System.out.println("3. Update Food Item");
            System.out.println("4. Delete Food Item");
            System.out.println("5. Logout");
            System.out.print("Enter choice: ");

            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    addFood(con);
                    break;
                case 2:
                    viewFood(con);
                    break;
                case 3:
                    updateFood(con);
                    break;
                case 4:
                    deleteFood(con);
                    break;
                case 5:
                    return;
                default:
                    System.out.println("Invalid choice!");
            }
        }
    }

    // ================= ADD FOOD =================

    static void addFood(Connection con) throws SQLException {
        sc.nextLine();

        System.out.print("Enter Food Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Category: ");
        String category = sc.nextLine();

        System.out.print("Enter Price: ");
        double price = sc.nextDouble();
        sc.nextLine();

        System.out.print("Enter Availability (Available/Not Available): ");
        String availability = sc.nextLine();

        String query = "INSERT INTO FoodItem (FoodName, Category, Price, Availability) VALUES (?, ?, ?, ?)";
        PreparedStatement pst = con.prepareStatement(query);

        pst.setString(1, name);
        pst.setString(2, category);
        pst.setDouble(3, price);
        pst.setString(4, availability);

        pst.executeUpdate();
        System.out.println("Food Item Added Successfully!");
    }

    // ================= VIEW FOOD =================

    static void viewFood(Connection con) throws SQLException {

        String query = "SELECT * FROM FoodItem";
        Statement stmt = con.createStatement();
        ResultSet rs = stmt.executeQuery(query);

        System.out.println("\n--- Food Items ---");
        while (rs.next()) {
            System.out.println("ID: " + rs.getInt("FoodID")
                    + " | Name: " + rs.getString("FoodName")
                    + " | Category: " + rs.getString("Category")
                    + " | Price: " + rs.getDouble("Price")
                    + " | Availability: " + rs.getString("Availability"));
        }
    }

    // ================= UPDATE FOOD =================

    static void updateFood(Connection con) throws SQLException {
        System.out.print("Enter Food ID to Update: ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter New Price: ");
        double price = sc.nextDouble();
        sc.nextLine();

        String query = "UPDATE FoodItem SET Price=? WHERE FoodID=?";
        PreparedStatement pst = con.prepareStatement(query);

        pst.setDouble(1, price);
        pst.setInt(2, id);

        int rows = pst.executeUpdate();

        if (rows > 0)
            System.out.println("Food Item Updated Successfully!");
        else
            System.out.println("Food ID Not Found!");
    }

    // ================= DELETE FOOD =================

    static void deleteFood(Connection con) throws SQLException {
        System.out.print("Enter Food ID to Delete: ");
        int id = sc.nextInt();

        String query = "DELETE FROM FoodItem WHERE FoodID=?";
        PreparedStatement pst = con.prepareStatement(query);

        pst.setInt(1, id);

        int rows = pst.executeUpdate();

        if (rows > 0)
            System.out.println("Food Item Deleted Successfully!");
        else
            System.out.println("Food ID Not Found!");
    }
}

