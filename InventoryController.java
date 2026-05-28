import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Scanner;

public class InventoryController {

    Scanner sc = new Scanner(System.in);

    Connection con = DBConnection.getConnection();

    // ADD PRODUCT
    public void addProduct() {

        try {

            System.out.print("Enter Product ID : ");
            int id = sc.nextInt();
            sc.nextLine();

            System.out.print("Enter Product Name : ");
            String name = sc.nextLine();

            System.out.print("Enter Product Price : ");
            double price = sc.nextDouble();

            System.out.print("Enter Product Quantity : ");
            int quantity = sc.nextInt();

            String query = "INSERT INTO product VALUES (?, ?, ?, ?)";

            PreparedStatement ps = con.prepareStatement(query);

            ps.setInt(1, id);
            ps.setString(2, name);
            ps.setDouble(3, price);
            ps.setInt(4, quantity);

            ps.executeUpdate();

            System.out.println("Product Added Successfully!");

        } catch (Exception e) {

            System.out.println(e);
        }
    }

// VIEW PRODUCTS
public void viewProducts() {

    try {

        String query = "SELECT * FROM product";

        PreparedStatement ps = con.prepareStatement(query);

        ResultSet rs = ps.executeQuery();

        System.out.println("\n==============================================================");

        System.out.printf("%-10s %-20s %-15s %-10s\n",
                "ID", "NAME", "PRICE", "QUANTITY");

        System.out.println("==============================================================");

        while(rs.next()) {

            System.out.printf("%-10d %-20s %-15.2f %-10d\n",
                    rs.getInt(1),
                    rs.getString(2),
                    rs.getDouble(3),
                    rs.getInt(4));
        }

        System.out.println("==============================================================");

    } catch (Exception e) {

        System.out.println(e);
    }
}

    // UPDATE STOCK
    public void updateStock() {

        try {

            System.out.print("Enter Product ID : ");
            int id = sc.nextInt();

            System.out.print("Enter New Quantity : ");
            int quantity = sc.nextInt();

            String query =
                    "UPDATE product SET quantity = ? WHERE product_id = ?";

            PreparedStatement ps = con.prepareStatement(query);

            ps.setInt(1, quantity);
            ps.setInt(2, id);

            int rows = ps.executeUpdate();

            if(rows > 0) {

                System.out.println("Stock Updated Successfully!");

            } else {

                System.out.println("Product Not Found!");
            }

        } catch (Exception e) {

            System.out.println(e);
        }
    }

    // REMOVE PRODUCT
    public void removeProduct() {

        try {

            System.out.print("Enter Product ID : ");
            int id = sc.nextInt();

            String query =
                    "DELETE FROM product WHERE product_id = ?";

            PreparedStatement ps = con.prepareStatement(query);

            ps.setInt(1, id);

            int rows = ps.executeUpdate();

            if(rows > 0) {

                System.out.println("Product Removed Successfully!");

            } else {

                System.out.println("Product Not Found!");
            }

        } catch (Exception e) {

            System.out.println(e);
        }
    }
}