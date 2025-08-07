import java.sql.*;

public class MysqlCon1 {
    public static void main(String args[]) {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/cce", "root", "Gowtham2005@");
            Statement stmt = con.createStatement();

            int x0 = stmt.executeUpdate(
                    "insert into stdf values(1,'Raju','23UCC066', 'CCE', 'SMVEC','btech@gmail.com')");
            int x1 = stmt.executeUpdate(
                    "insert into stdf values(2,'Varma','23IT066', 'IT', 'IFET','btech@gmail.com')");
            ResultSet rs = stmt.executeQuery("select * from stdf");
            for (int i = 1; i <= 2; i++)
                if (rs.next()) {
                    System.out.println("Id: " + rs.getInt(1));
                    System.out.println("regno: " + rs.getString(3));
                    System.out.println("name:" + rs.getString(2));
                    System.out.println("E-mail :" + rs.getString(6));
                    System.out.println("college :" + rs.getString(5));
                    System.out.println("dep :" + rs.getString(4));
                    System.out.println();
                }
            String newemail = "Manakula@smvec.ac.in";
            String nregn = "20UCC060";
            String nnmae = "Rahulkumar";
            int x2 = stmt.executeUpdate("update stdf set name = 'Rahulkumar' WHERE Id=2");
            int x3 = stmt.executeUpdate("delete from stdf WHERE Id = 1");
            if (x3 > 0)
                System.out.println("Successfully Table is modified");

            ResultSet rs1 = stmt.executeQuery("select * from stdf");
            if (rs1.next()) {
                System.out.println("Id: " + rs1.getInt(1));
                System.out.println("regno: " + rs1.getString(3));
                System.out.println("name:" + rs1.getString(2));
                System.out.println("E-mail :" + rs1.getString(6));
                System.out.println("college :" + rs1.getString(5));
                System.out.println("dep :" + rs1.getString(4));
            } else {
                System.out.println("No such user id is already registered");
            }

            con.close();
        } catch (Exception e) {
            System.out.println(e);
        }
    }
}