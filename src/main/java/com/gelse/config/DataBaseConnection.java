package com.gelse.config;

import java.io.IOException;
import java.io.InputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.util.Properties;

public class DataBaseConnection {

    private static Connection connection;

    private DataBaseConnection(){}

    public static Connection getConnection() {
        if(connection == null){
            try {

                Properties properties = new Properties();
                InputStream input = DataBaseConnection.class.getClassLoader().getResourceAsStream("db.properties");

                if(input == null){
                    throw new RuntimeException("No se encontró db.properties");
                }
                properties.load(input);
                String url = properties.getProperty("db.url");
                String username = properties.getProperty("db.username");
                String password = properties.getProperty("db.password");

                connection = DriverManager.getConnection(url, username, password);

            } catch (Exception e){
                throw new RuntimeException("Error conectado con la base de datos", e);
            }
        }
        return connection;
    }
}
