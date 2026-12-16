package perpustakaan;

/** Strategy: denda 50% dan maksimal Rp10.000 per transaksi. */
public class DendaKeringanan implements FineStrategy {
    private static final long BATAS_MAKSIMAL = 10_000;

    @Override
    public long hitung(int hariTerlambat, Item item) {
        long denda = (long) hariTerlambat * item.getDendaPerHari() / 2;
        return Math.min(denda, BATAS_MAKSIMAL);
    }

    @Override public String namaAturan() { return "Denda Keringanan (50%, maks Rp10.000)"; }
}