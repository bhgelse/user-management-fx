package com.gelse;

import com.gelse.config.DataBaseConnection;

public class TestDataBaseConnection {

    public static void main(String[] args){
        var connection = DataBaseConnection.getConnection();
        System.out.println("Connection: " + connection);
    }
}
