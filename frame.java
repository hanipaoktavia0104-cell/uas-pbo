package inventori;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;

public class frame extends JFrame {
    private static final long serialVersionUID = 1L;
    private JTable table;
    private DefaultTableModel model;
    private JTextField txtNama, txtId;
    
    // Menghubungkan ke class transaksi
    private transaksi logic = new transaksi();

    public frame() {
        setTitle("Sistem Inventaris Lab");
        setSize(600, 450);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        // --- Panel Input (Bagian Atas) ---
        JPanel pnlInput = new JPanel(new GridLayout(3, 2));
        pnlInput.setBorder(BorderFactory.createTitledBorder("Form Permintaan Alat"));
        
        pnlInput.add(new JLabel(" Nama Pemohon:"));
        txtNama = new JTextField(); 
        pnlInput.add(txtNama);
        
        pnlInput.add(new JLabel(" ID Alat yang Diminta:"));
        txtId = new JTextField(); 
        pnlInput.add(txtId);
        
        // Perubahan Nama Tombol menjadi "Minta Alat"
        JButton btnMinta = new JButton("Minta Alat");
        btnMinta.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                // Memanggil metode eksekusiMinta
                eksekusiMinta();
            }
        });
        
        pnlInput.add(new JLabel("")); 
        pnlInput.add(btnMinta);
        add(pnlInput, BorderLayout.NORTH);

        // --- Tabel Data (Bagian Tengah) ---
        model = new DefaultTableModel(new String[]{"ID", "Nama Alat", "Stok Tersedia"}, 0);
        table = new JTable(model);
        add(new JScrollPane(table), BorderLayout.CENTER);

        // Memuat data saat aplikasi dijalankan
        muatData();
    }

    /**
     * Metode eksekusiMinta sebagai pengganti eksekusiPinjam
     */
    private void eksekusiMinta() {
        try {
            String nama = txtNama.getText().trim();
            String idStr = txtId.getText().trim();

            if (nama.isEmpty() || idStr.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Nama dan ID tidak boleh kosong!");
                return;
            }

            int idAlat = Integer.parseInt(idStr);
            
            // Logika tetap menggunakan method prosesPinjam dari class transaksi
            if(logic.prosesPinjam(nama, idAlat)) {
                JOptionPane.showMessageDialog(this, "Permintaan Berhasil Diproses!");
                txtNama.setText("");
                txtId.setText("");
                muatData(); // Refresh tabel
            } else {
                JOptionPane.showMessageDialog(this, "Gagal! Stok habis atau ID alat tidak ditemukan.");
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "ID Alat harus berupa angka!");
        }
    }

    private void muatData() {
        model.setRowCount(0);
        // Validasi koneksi agar tidak null
        if (koneksi.getKoneksi() == null) {
            return;
        }
        
        List<alat> data = logic.getAllAlat();
        for (int i = 0; i < data.size(); i++) {
            alat a = (alat) data.get(i);
            model.addRow(new Object[]{a.getId(), a.getNama(), a.getStok()});
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            public void run() { 
                try {
                    UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
                } catch (Exception e) {}
                new frame().setVisible(true); 
            }
        });
    }
}