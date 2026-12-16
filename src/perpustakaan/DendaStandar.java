package perpustakaan;

/** Strategy: denda penuh per hari terlambat. */
public class DendaStandar implements FineStrategy {
    @Override
    public long hitung(int hariTerlambat, Item item) {
        return (long) hariTerlambat * item.getDendaPerHari();
    }

    @Override public String namaAturan() { return "Denda Standar"; }
}
