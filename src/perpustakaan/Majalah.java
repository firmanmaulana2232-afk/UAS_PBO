package perpustakaan;

public class Majalah extends Item {
    private String edisi;

    public Majalah(String id, String judul, String edisi, int stok) {
        super(id, judul, stok);
        this.edisi = edisi;
    }

    public String getEdisi() { return edisi; }

    @Override public String getJenis() { return "Majalah"; }
    @Override public int getMasaPinjamHari() { return 3; }
    @Override public long getDendaPerHari() { return 500; }

    @Override public String toString() { return super.toString() + " | edisi=" + edisi; }
}
