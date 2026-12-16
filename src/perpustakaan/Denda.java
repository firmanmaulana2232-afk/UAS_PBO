package perpustakaan;

/** Denda dimiliki oleh satu Peminjaman (composition). */
public class Denda {
    private final long jumlah;
    private final int hariTerlambat;
    private boolean lunas;

    Denda(long jumlah, int hariTerlambat) {
        this.jumlah = jumlah;
        this.hariTerlambat = hariTerlambat;
        this.lunas = (jumlah == 0);
    }

    public long getJumlah() { return jumlah; }
    public int getHariTerlambat() { return hariTerlambat; }
    public boolean isLunas() { return lunas; }

    void bayar() {
        if (lunas) throw new PerpustakaanException("Denda sudah lunas");
        lunas = true;
    }
}
