import java.sql.Connection;
import java.sql.DriverManager;
public class Javaclass49 {
    public static void main(String[] args) {
        try{
            System.out.println("Java Class 49. Database Operations in Java");
            dbConnection();



        } catch (Exception e) {
            System.out.println("failed! "+e.getMessage());
        }
    }
    public static Connection dbConnection() throws Exception {
        String driver = "com.mysql.cj.jdbc.Driver";
        String url = "jdbc:mysql://localhost:3306/fci_dsap_devdb";
        String user = "root";
        String password = "";

        try{
            System.out.println("connecting to database...");
            Class.forName(driver);
            Connection con = DriverManager.getConnection(url,user,password);
            System.out.println("connection established");
            return con;
        } catch (Exception e) {
            System.out.println("failed to connect with db! "+e.getMessage());
            throw new Exception(e);
        }
    }
}
