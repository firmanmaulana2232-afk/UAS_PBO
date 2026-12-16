package perpustakaan;

/** Exception khusus untuk pelanggaran aturan bisnis perpustakaan. */
public class PerpustakaanException extends RuntimeException {
    public PerpustakaanException(String pesan) {
        super(pesan);
    }
}
