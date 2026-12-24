package com.pluralsight;

import org.apache.commons.dbcp2.BasicDataSource;

import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class DataManager {

    private BasicDataSource dataSource;

    public DataManager(BasicDataSource dataSource) {
        this.dataSource = dataSource;
    }

    public void displayProducts() {
        String sql = "SELECT ProductName, UnitPrice, ProductID, UnitsInStock FROM products";

        try (Connection connection = dataSource.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql);
             ResultSet results = statement.executeQuery()) {
            while (results.next()) {
                String name = results.getString("ProductName");
                BigDecimal price = results.getBigDecimal("Unitprice");
                int productID = results.getInt("ProductID");
                int stock = results.getInt("UnitsInStock");
                System.out.println("Product ID: " + productID);
                System.out.println("Name: " + name);
                System.out.printf("Price:  $%.2f%n", price);
                System.out.println("Stock: " + stock);
                System.out.println("----------------------------");

            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void displayCustomers() {
        String sql = "SELECT ContactName, CompanyName, City, Country, Phone FROM customers ORDER BY Country";

        try (Connection connection = dataSource.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql);
             ResultSet results = statement.executeQuery()) {
            while (results.next()) {
                String contactName = results.getString("ContactName");
                String companyName = results.getString("CompanyName");
                String city = results.getString("City");
                String country = results.getString("Country");
                String phone = results.getString("Phone");
                System.out.println("Contact: " + contactName);
                System.out.println("Company: " + companyName);
                System.out.println("City: " + city);
                System.out.println("Country: " + country);
                System.out.println("Phone: " + phone);
                System.out.println("-------------------------------");



            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

}
