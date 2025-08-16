package DB;

import java.sql.Connection;
import java.sql.DriverManager;

public class DbConnection {
    public static Connection getConnection() throws Exception {

        String url = "jdbc:mysql://localhost:3306/herogame?useSSL=false&serverTimezone=UTC";

        String user = "root";
        String pass = "root";


        Class.forName("com.mysql.cj.jdbc.Driver");


        return DriverManager.getConnection(url, user, pass);
    }
}
