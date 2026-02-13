package inventori;

public class alat {
    private int id_alat;
    private String nama_alat;
    private int stok;

    public alat(int id, String nama, int stok) {
        this.id_alat = id;
        this.nama_alat = nama;
        this.stok = stok;
    }

    public int getId() { return id_alat; }
    public String getNama() { return nama_alat; }
    public int getStok() { return stok; }
}