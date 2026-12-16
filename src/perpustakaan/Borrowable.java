package perpustakaan;

/** Interface 1: kontrak untuk objek yang dapat dipinjam. */
public interface Borrowable {
    boolean bisaDipinjam();
    void kurangiStok();
    void tambahStok();
}
