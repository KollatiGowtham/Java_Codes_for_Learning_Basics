import java.sql.*;
import java.util.Scanner;

class Exp_8 {
    public static void main(String args[]) {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/cce", "root", "Gowtham2005@");
            Statement stmt = con.createStatement();
            String q0 = "create database store";
            stmt.executeUpdate(q0);
            String q01 = "use store";
            stmt.executeUpdate(q01);
            Statement stmt1 = con.createStatement();
            String q1 = "create table sales_details(Id int NOT NULL AUTO_INCREMENT,Product_Name varchar(255),Quantity varchar (255),Price int,PRIMARY KEY (Id));";
            stmt1.executeUpdate(q1);
            int x = 1;
            while (x == 1) {
                Scanner scs = new Scanner(System.in);
                Scanner sci = new Scanner(System.in);
                Scanner scs2 = new Scanner(System.in);
                System.out.println("Press 1 to add a new Item\nPress 2 to end the bill");
                int op = sci.nextInt();
                if (op == 1) {
                    System.out.println("Enter the Name of the product: ");
                    String pname = scs.nextLine();
                    System.out.println("Enter the Quantity of the product: ");
                    String pqty = scs2.nextLine();
                    System.out.println("Enter the Price of the product: ");
                    int pprice = sci.nextInt();
                    PreparedStatement stmt2 = con.prepareStatement(
                            "insert into sales_details(Product_Name,Quantity,Price) values(?,?,?)");
                    stmt2.setString(1, pname);
                    stmt2.setString(2, pqty);
                    stmt2.setInt(3, pprice);
                    stmt2.executeUpdate();
                } else
                    x = 2;
            }
        } catch (Exception e) {
            System.out.println(e);
        }
    }
}
