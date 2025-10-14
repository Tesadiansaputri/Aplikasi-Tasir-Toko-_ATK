/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author ADVAN
 */
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class KoneksiDB {
    private static Connection conn;

    public static Connection getConnection() {
        if (conn == null) {
            try {
                String url = "jdbc:mysql://localhost:3306/pos_db"; // ganti db_kasir sesuai nama DB kamu
                String user = "root";  // default user
                String pass = "";      // password MySQL (isi kalau ada)

                conn = DriverManager.getConnection(url, user, pass);
                System.out.println("✅ Koneksi berhasil ke database!");
            } catch (SQLException e) {
                System.out.println("❌ Koneksi gagal: " + e.getMessage());
            }
        }
        return conn;
    }
}
