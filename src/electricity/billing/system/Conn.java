package electricity.billing.system;

import java.sql.*;

public class Conn {

    Connection c;
    Statement s;

    Conn() {
        try {

            // Load MySQL Driver
            Class.forName("com.mysql.cj.jdbc.Driver");

            // Create Connection
            c = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3305/ebs",
                    "root",
                    "123456"
            );

            // Create Statement
            s = c.createStatement();

            System.out.println("Database Connected Successfully");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
