package com.pluralsight;

import org.apache.commons.dbcp2.BasicDataSource;

import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class Main {
    public static void main(String[] args) {

        BasicDataSource dataSource = new BasicDataSource();
        dataSource.setUrl("jdbc:mysql://localhost:3306/northwind");
        dataSource.setUsername("root");
        dataSource.setPassword(System.getenv("DB_PASSWORD"));

        String sql = "SELECT ProductName, UnitPrice FROM products";

        try (Connection connection = dataSource.getConnection();
            PreparedStatement statement = connection.prepareStatement(sql);
            ResultSet results = statement.executeQuery()) {
            while (results.next()) {
                String name = results.getString("ProductName");
                BigDecimal price = results.getBigDecimal("Unitprice");
                System.out.printf("%s: $%.2f%n", name, price);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }


    }
}
