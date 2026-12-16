package perpustakaan;

public class DVD extends Item {
    private int durasiMenit;

    public DVD(String id, String judul, int durasiMenit, int stok) {
        super(id, judul, stok);
        this.durasiMenit = durasiMenit;
    }

    public int getDurasiMenit() { return durasiMenit; }

    @Override public String getJenis() { return "DVD"; }
    @Override public int getMasaPinjamHari() { return 2; }
    @Override public long getDendaPerHari() { return 2000; }

    @Override public String toString() { return super.toString() + " | durasi=" + durasiMenit + " menit"; }
}
