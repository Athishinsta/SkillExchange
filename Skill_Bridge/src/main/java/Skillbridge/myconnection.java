package Skillbridge;

import java.sql.Connection;
import java.sql.DriverManager;

public class myconnection {
	
	public static Connection getConnection() {

        Connection con = null;

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            con = DriverManager.getConnection(
                "jdbc:mysql://localhost/skillbridge",
                "root",
                "root"
            );

        } catch(Exception e) {
        }

        System.out.println();
        return con;
    }

}
