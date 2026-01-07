package com.codegnan.factory;

import java.sql.Connection;
import java.sql.DriverManager;

public class ConnectionFactory {

    private static final String URL =
    		"jdbc:mysql://localhost:3306/metrodb";
    private static final String USER = "root";
    private static final String PASSWORD = "raveendar42";

    public static Connection getConnection() throws Exception {
        Class.forName("com.mysql.cj.jdbc.Driver");
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
}