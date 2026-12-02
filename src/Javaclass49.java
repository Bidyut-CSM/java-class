import java.sql.*;
import java.util.HashMap;
import java.util.UUID;

public class Javaclass49 {
      public static void main(String[] args) {
        try{
            System.out.println("Java Class 49. Database Operations in Java");
            Connection db= dbConnection();
            getData(db);
            // insertData(db);
            // deleteData(db,13);

            // HashMap<String, String> user = randomUser();
            // updateData(db,1,user.get("name"),user.get("email"));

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
    public static void getData(Connection db){
        try {
         Statement st =  db.createStatement();
         System.out.println("fetching data from db..");
         ResultSet result = st.executeQuery("SELECT * FROM users;");
         while (result.next()){
             System.out.println(
                     result.getInt("id") + " | " + result.getString("name") + " | " + result.getString("email")
             );
         }

        }catch (Exception e){
            System.out.println("failed to fetch data! "+e.getMessage());
        }
    }
    public static void insertData(Connection db){
        try {
            System.out.println("inserting data into db..");
            String sql = "INSERT INTO users (name, email) VALUES (?, ?)";
            Connection con = db;
            PreparedStatement ps = con.prepareStatement(sql,Statement.RETURN_GENERATED_KEYS);
            HashMap<String, String> user = randomUser();
            ps.setString(1, user.get("name"));
            ps.setString(2, user.get("email"));

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Data inserted successfully! "+rows);
                ResultSet result = ps.getGeneratedKeys();
                if (result.next()) {
                   int insertedId = result.getInt(1);
                   System.out.println("Inserted Record ID: " + insertedId);
                }
            }
            getData(db);
        }catch (Exception e){
            System.out.println("failed to insert data! "+e.getMessage());
        }
    }
    public static void deleteData(Connection db, int id) {
        try {
            System.out.println("Deleting data from DB..");
            String sql = "DELETE FROM users WHERE id = ?";
            try (PreparedStatement ps = db.prepareStatement(sql)) {
                ps.setInt(1, id);
                int rows = ps.executeUpdate();
                if (rows > 0) {
                    System.out.println("Record deleted successfully! ID: " + id);
                } else {
                    System.out.println("No record found with ID: " + id);
                }
            }
            getData(db);
        } catch (Exception e) {
            System.out.println("Failed to delete data! " + e.getMessage());
        }
    }
    public static void updateData(Connection db, int id, String name, String email) {
        try {
            System.out.println("Updating data in DB..");
            String sql = "UPDATE users SET name = ?, email = ? WHERE id = ?";
            try (PreparedStatement ps = db.prepareStatement(sql)) {
                ps.setString(1, name);
                ps.setString(2, email);
                ps.setInt(3, id);
                int rows = ps.executeUpdate();

                if (rows > 0) {
                    System.out.println("Record updated successfully! ID: " + id);
                } else {
                    System.out.println("No record found with ID: " + id);
                }
            }
            getData(db);
        } catch (Exception e) {
            System.out.println("Failed to update data! " + e.getMessage());
        }
    }
    public static HashMap<String, String> randomUser() {
       String randomId = UUID.randomUUID().toString()
                .replace("-", "")
                .substring(0, 5);

        String name = "user_" + randomId;
        String email = "user_" + randomId + "@gmail.com";
        HashMap<String, String> user = new HashMap<>();
        user.put("name", name);
        user.put("email", email);

        return user;
    }
}
