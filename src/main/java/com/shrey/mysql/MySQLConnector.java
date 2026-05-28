package com.shrey.mysql;

import java.sql.Statement;
import java.io.IOException;
import java.io.InputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.util.Properties;

public class MySQLConnector {
    public static void main(String[] args) {

        Properties props = new Properties();

        try (
            InputStream input = MySQLConnector.class.getClassLoader().getResourceAsStream("properties.properties")
        ) {
            if(input == null) {
                System.out.println("Unable to find properties.properties!");
                return;
            }

            props.load(input);

            try (Connection connection = DriverManager.getConnection(
                props.getProperty("db.url"),
                props.getProperty("db.user"),
                props.getProperty("db.password")
            );

            Statement stmt = connection.createStatement();
            ResultSet rs = stmt.executeQuery("SHOW DATABASES");
        ) {
            System.out.println("Connected to database!!");
            while (rs.next()) {
                System.out.println("- " + rs.getString(1));
            }
        } catch(Exception e) {
            e.printStackTrace();
        }
        } catch (IOException e1) {
            e1.printStackTrace();
        } 
    }
}
