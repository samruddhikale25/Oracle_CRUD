import java.util.Scanner;
import java.sql.DriverManager;
import java.sql.*;
class CRUD {
    public static void main(String[] args) {
        String oracleDriver = "oracle.jdbc.driver.OracleDriver";
        String oracleURL = "jdbc:oracle:thin:@localhost:1521:xe";
        String userName = "system";
        String password = "rssofttecs";
        try {
            Class.forName(oracleDriver);
            Connection con = DriverManager.getConnection(oracleURL,userName,password);
            System.out.println("Connection Successfull...");
            Scanner sc = new Scanner(System.in);
            int choice;
            do {
                System.out.println("\n==== Students CRUD Menu ====");
                System.out.println("1. Insert Student");
                System.out.println("2. Update Student");
                System.out.println("3. Delete Student");
                System.out.println("4. View All Students");
                System.out.println("5. Exit");
                System.out.println("Enter your Choice: ");
                choice = sc.nextInt();
                switch (choice) {
                    case 1:
                        PreparedStatement ps1 = con.prepareStatement("Insert into Student Values(?,?,?,?)");
                        System.out.println("Student_id: ");
                        ps1.setInt(1,sc.nextInt());
                        sc.nextLine();
                        System.out.println("Name: ");
                        ps1.setString(2, sc.nextLine());
                        System.out.println("Course: ");
                        ps1.setString(3,sc.nextLine());
                        System.out.println("Age: ");
                        ps1.setInt(4,sc.nextInt());
                        ps1.executeUpdate();
                        System.out.println("Student inserted successfully..");
                        ps1.close();
                        break;
                    case 2:
                        PreparedStatement ps2 = con.prepareStatement("Update student set course=? where student_id=?");
                        sc.nextLine();
                        System.out.println("New Course: ");
                        ps2.setString(1,sc.nextLine());
                        System.out.println("Student_id: ");
                        ps2.setInt(2,sc.nextInt());
                        ps2.executeUpdate();
                        System.out.println("Course Updated sucessfully...");
                        ps2.close();
                        break;
                    case 3:
                        PreparedStatement ps3 = con.prepareStatement("Delete from Student where student_id=?");
                        System.out.println("Student_id: ");
                        ps3.setInt(1,sc.nextInt());
                        ps3.executeUpdate();
                        System.out.println("Record deleted sucessfully");
                        ps3.close();
                        break;
                    case 4:
                        Statement st = con.createStatement();
                        ResultSet rs = st.executeQuery("Select * from Student");
                        while (rs.next()) {
                            System.out.println(rs.getInt(1)+" "+rs.getString(2)+" "+ rs.getString(3)+" "+ rs.getInt(4));
                        }
                        rs.close();
                        st.close();
                        break;
                    case 5:
                        System.out.println("Existing program...");
                        break;
                    default:
                        System.out.println("Invalid choice!");
                }
            }
            while (choice != 5);
            con.close();
            sc.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}