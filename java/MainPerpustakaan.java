// Class Kategori
class Kategori {
    private final String idKategori;
    private final String namaKategori;

    public Kategori(String idKategori, String namaKategori) {
        this.idKategori = idKategori;
        this.namaKategori = namaKategori;
    }

    // Getter
    public String getNamaKategori() {
        return namaKategori;
    }

    public void infoKategori() {
        System.out.println("Kategori: " + namaKategori + " (" + idKategori + ")");
    }
}

// Class Buku
class Buku {
    private final String isbn;
    private final String judul;
    private final String penulis;
    private final Kategori kategori; // Relasi Association ke class Kategori

    public Buku(String isbn, String judul, String penulis, Kategori kategori) {
        this.isbn = isbn;
        this.judul = judul;
        this.penulis = penulis;
        this.kategori = kategori;
    }

    public void tampilkanDetailBuku() {
        System.out.println("===== DETAIL BUKU =====");
        System.out.println("ISBN    : " + isbn);
        System.out.println("Judul   : " + judul);
        System.out.println("Penulis : " + penulis);
        // Mengambil data dari objek kategori
        System.out.println("Genre   : " + kategori.getNamaKategori());
        System.out.println("=======================");
    }
}

// Main Class untuk menjalankan program
public class MainPerpustakaan {
    public static void main(String[] args) {
        // 1. Buat objek kategori terlebih dahulu
        Kategori sains = new Kategori("K001", "Sains & Teknologi");

        // 2. Buat objek buku dan hubungkan dengan kategori
        Buku buku1 = new Buku(
            "978-602-123", 
            "Fisika Kuantum itu Mudah", 
            "Dr. Einstein Jr.", 
            sains
        );

        // 3. Tampilkan hasil
        buku1.tampilkanDetailBuku();
    }
}