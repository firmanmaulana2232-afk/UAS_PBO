package perpustakaan;

/** Abstract class: induk semua koleksi perpustakaan. */
public abstract class Item implements Borrowable {
    private final String id;
    private String judul;
    private int stok;

    protected Item(String id, String judul, int stok) {
        if (id == null || id.isBlank()) throw new PerpustakaanException("ID item tidak boleh kosong");
        this.id = id;
        setJudul(judul);
        setStok(stok);
    }

    public String getId() { return id; }
    public String getJudul() { return judul; }
    public int getStok() { return stok; }

    public void setJudul(String judul) {
        if (judul == null || judul.isBlank()) throw new PerpustakaanException("Judul tidak boleh kosong");
        this.judul = judul;
    }

    public void setStok(int stok) {
        if (stok < 0) throw new PerpustakaanException("Stok tidak boleh negatif");
        this.stok = stok;
    }

    @Override public boolean bisaDipinjam() { return stok > 0; }

    @Override public void kurangiStok() {
        if (stok <= 0) throw new PerpustakaanException("Stok habis untuk: " + judul);
        stok--;
    }

    @Override public void tambahStok() { stok++; }

    /** Method abstract: tiap jenis item punya aturan sendiri. */
    public abstract String getJenis();
    public abstract int getMasaPinjamHari();
    public abstract long getDendaPerHari();

    @Override
    public String toString() {
        return String.format("%-6s | %-7s | %-28s | stok=%d | masa pinjam=%d hari",
                id, getJenis(), judul, stok, getMasaPinjamHari());
    }
}
