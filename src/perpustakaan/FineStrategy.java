package perpustakaan;

/** Interface 2 (Design Pattern: Strategy): aturan perhitungan denda. */
public interface FineStrategy {
    long hitung(int hariTerlambat, Item item);
    String namaAturan();
}
