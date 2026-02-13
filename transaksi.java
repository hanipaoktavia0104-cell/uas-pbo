package inventori;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class transaksi {
    
    public List<alat> getAllAlat() {
        List<alat> list = new ArrayList<>();
        String sql = "SELECT * FROM alat";
        Connection conn = koneksi.getKoneksi();
        
        if (conn != null) {
            try {
                Statement stmt = conn.createStatement();
                ResultSet rs = stmt.executeQuery(sql);
                while (rs.next()) {
                    list.add(new alat(
                        rs.getInt("id_alat"), 
                        rs.getString("nama_alat"), 
                        rs.getInt("stok")
                    ));
                }
                rs.close();
                stmt.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
        return list;
    }

    public boolean prosesPinjam(String nama, int id) {
        Connection conn = koneksi.getKoneksi();
        String sqlSimpan = "INSERT INTO peminjaman (nama_peminjam, id_alat, tgl_pinjam, status) VALUES (?, ?, CURDATE(), 'Dipinjam')";
        String sqlUpdate = "UPDATE alat SET stok = stok - 1 WHERE id_alat = ? AND stok > 0";

        try {
            conn.setAutoCommit(false);
            
            // Simpan Data Pinjam
            PreparedStatement ps1 = conn.prepareStatement(sqlSimpan);
            ps1.setString(1, nama);
            ps1.setInt(2, id);
            ps1.executeUpdate();

            // Update Stok
            PreparedStatement ps2 = conn.prepareStatement(sqlUpdate);
            ps2.setInt(1, id);
            int updated = ps2.executeUpdate();

            if (updated > 0) {
                conn.commit();
                return true;
            } else {
                conn.rollback();
                return false;
            }
        } catch (SQLException e) {
            try { conn.rollback(); } catch (Exception ex) {}
            return false;
        }
    }
}