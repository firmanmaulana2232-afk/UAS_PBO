package perpustakaan;

public class Buku extends Item {
    private String penulis;

    public Buku(String id, String judul, String penulis, int stok) {
        super(id, judul, stok);
        this.penulis = penulis;
    }

    public String getPenulis() { return penulis; }

    @Override public String getJenis() { return "Buku"; }
    @Override public int getMasaPinjamHari() { return 7; }
    @Override public long getDendaPerHari() { return 1000; }

    @Override public String toString() { return super.toString() + " | penulis=" + penulis; }
}
