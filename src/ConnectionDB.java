import java.sql.Connection;
import java.sql.DriverManager;

public class ConnectionDB {
    private static Connection con = null;

    public static Connection getConnection(){
        try {
            con = DriverManager.getConnection("jdbc:mysql://localhost:3306/university",
                    "root",
                    "Ufar2020");
        }
        catch(Exception e){
            System.out.println(e);
        }
        System.out.println(con);
        return con;
    }
} 