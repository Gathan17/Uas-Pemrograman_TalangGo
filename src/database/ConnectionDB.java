package database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConnectionDB {

    private Connection conn;

    public Connection connect() {

        try {

            Class.forName("com.mysql.jdbc.Driver");

            conn = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/talanggo_db",
                "root",
                ""
            );

            System.out.println("Koneksi Berhasil!");

        } catch (ClassNotFoundException e) {

            System.out.println("Driver MySQL tidak ditemukan!");
            e.printStackTrace();

        } catch (SQLException e) {

            System.out.println("Koneksi Gagal!");
            e.printStackTrace();

        }

        return conn;
    }
}