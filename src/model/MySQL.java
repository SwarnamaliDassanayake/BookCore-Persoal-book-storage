/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

/**
 *
 * @author DELL
 */
public class MySQL {
    
    // Database connection
    private static Connection connection;
 
    // Static block for connection setup
    static { 
        try {
            // Load the MySQL JDBC driver
            Class.forName("com.mysql.cj.jdbc.Driver");
            
            // Establish the database connection
            connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/book_store", "root", "Smali@336#Pradeepa916$420");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Execute queries
    public static ResultSet execute(String query) throws Exception {

        Statement statement = connection.createStatement();

        if (query.startsWith("SELECT")) { // Search
            return statement.executeQuery(query);

        } else { // Insert, update, delete
            int result = statement.executeUpdate(query);
            return null;
        }
    }

    public static void main(String[] args) {
        try {
            // Create the book_store database and tables
            String createDatabaseQuery = "CREATE DATABASE IF NOT EXISTS book_store";
            String useDatabaseQuery = "USE book_store";
            
            String createChildrenSectionTable = "CREATE TABLE IF NOT EXISTS `Children Section` ("
                    + "`accessionNo` INT(10) NOT NULL,"
                    + "`name` VARCHAR(45) NOT NULL,"
                    + "`registeredDate` DATE NOT NULL,"
                    + "`publishedDate` DATE NOT NULL,"
                    + "`pages` INT(10) NOT NULL,"
                    + "`price` INT(10) NOT NULL,"
                    + "`author_id` INT(10) NOT NULL,"
                    + "`company_id` INT(10) NOT NULL,"
                    + "PRIMARY KEY (`accessionNo`)"
                    + ") ENGINE=InnoDB CHARSET=utf8mb3 COLLATE=utf8mb3_general_ci";
            
            String createAuthorTable = "CREATE TABLE IF NOT EXISTS `Author` ("
                    + "`id` INT(10) AUTO_INCREMENT NOT NULL,"
                    + "`authorName` VARCHAR(45) NOT NULL,"
                    + "PRIMARY KEY (`id`)"
                    + ") ENGINE=InnoDB CHARSET=utf8mb3 COLLATE=utf8mb3_general_ci";
            
            String createCompanyTable = "CREATE TABLE IF NOT EXISTS `Company` ("
                    + "`id` INT(10) AUTO_INCREMENT NOT NULL,"
                    + "`companyName` VARCHAR(45) NOT NULL,"
                    + "`address` VARCHAR(70) NOT NULL,"
                    + "PRIMARY KEY (`id`)"
                    + ") ENGINE=InnoDB CHARSET=utf8mb3 COLLATE=utf8mb3_general_ci";
            
            execute(createDatabaseQuery);
            execute(useDatabaseQuery);
            execute(createChildrenSectionTable);
            execute(createAuthorTable);
            execute(createCompanyTable);
            
            System.out.println("Database and tables created successfully.");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}