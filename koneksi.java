package inventori;

import java.sql.Connection;
import java.sql.DriverManager;

public class koneksi {
    private static Connection con;

    public static Connection getKoneksi() {
        if (con == null) {
            try {
                // Memanggil driver secara eksplisit untuk JRE 1.8
                Class.forName("com.mysql.cj.jdbc.Driver"); 
                
                String url = "jdbc:mysql://localhost:3306/db_lab?useSSL=false&serverTimezone=UTC";
                String user = "root";
                String pass = "";
                
                con = DriverManager.getConnection(url, user, pass);
                System.out.println("Koneksi Berhasil!");
            } catch (Exception e) {
                System.out.println("Koneksi Gagal: " + e.getMessage());
            }
        }
        return con;
    }
}