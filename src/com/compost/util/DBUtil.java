package com.compost.util;
import java.sql.Connection;
import java.sql.DriverManager;
public class DBUtil {
    public static Connection getDBConnection() throws Exception {
        Class.forName("com.mysql.cj.jdbc.Driver");
        return DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/compostdb",
                "root",
                "1234"
        );
    }
}
