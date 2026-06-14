package pl.kiraga.example.coursera.module1.jdbc;

import java.sql.DriverManager;
import java.sql.SQLException;

public class JdbcMain {

    public static void main(String[] args) {

        String url = "jdbc:mysql://localhost:3306/spring-boot-microservices-example?allowPublicKeyRetrieval=true&useSSL=false";
        String user = "app_db_user";
        String password = "secret";

        try (var connection = DriverManager.getConnection(url, user, password)) {

            System.out.println("Connected to database");

            var statement = connection.createStatement();
            var resultSet = statement.executeQuery("SELECT * FROM users");
            while (resultSet.next()) {
                String name = resultSet.getString("name");
                String email = resultSet.getString("email");
                System.out.printf("name: %s%n", name);
                System.out.printf("email: %s%n%n", email);
            }

        } catch (SQLException e) {
            System.out.println("Connection failed!");
            e.printStackTrace();
        }

    }

}
