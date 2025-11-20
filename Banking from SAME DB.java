package com.pw;

import java.io.FileInputStream;
import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Properties;
import java.util.Scanner;

public class Bank {

    public static void main(String[] args) throws SQLException, IOException {

        Scanner sc = new Scanner(System.in);

        // Load DB properties
        FileInputStream fis = new FileInputStream("db.properties");
        Properties prop = new Properties();
        prop.load(fis);

        String url = prop.getProperty("url");
        String username = prop.getProperty("username");
        String password = prop.getProperty("password");

        // Connect
        Connection connection = DriverManager.getConnection(url, username, password);
        System.out.println("Connected Successfully!");

        // Disable autocommit for transaction
        connection.setAutoCommit(false);

        System.out.println("Enter amount to send:");
        int amount = sc.nextInt();
        sc.nextLine(); // clear buffer

        System.out.println("Enter sender name:");
        String sender = sc.nextLine();

        System.out.println("Enter receiver name:");
        String receiver = sc.nextLine();

        // SQL queries
        String send = "UPDATE BANK SET BLC = BLC - ? WHERE NAME = ?";
        String receive = "UPDATE BANK SET BLC = BLC + ? WHERE NAME = ?";

        PreparedStatement pst = connection.prepareStatement(send);
        PreparedStatement rst = connection.prepareStatement(receive);

        pst.setInt(1, amount);
        pst.setString(2, sender);

        rst.setInt(1, amount);
        rst.setString(2, receiver);

        try {
            int r1 = pst.executeUpdate();
            int r2 = rst.executeUpdate();

            if (r1 > 0 && r2 > 0) {
                connection.commit();
                System.out.println("Transaction Successful!");
            } else {
                connection.rollback();
                System.out.println("Transaction Failed! Rolled back.");
            }

        } catch (Exception e) {
            connection.rollback();
            System.out.println("Error occurred! Transaction rolled back.");
            e.printStackTrace();
        } finally {
            pst.close();
            rst.close();
            connection.close();
            System.out.println("Connection closed.");
        }
    }
}
