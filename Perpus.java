package Peminjaman;

public class Perpus {

    /**
     * Rifky Cahya Setyaji
     * 255150401111002
     * SI-A
     * **/
    public static void main(String[] args) {

        Penulis penulis1 = new Penulis("Andrea Hirata");
        Penulis penulis2 = new Penulis("Tere Liye");
        Penulis penulis3 = new Penulis("Dee Lestari");
        Penulis penulis4 = new Penulis("Budi Santoso");
        Penulis penulis5 = new Penulis("Rina Wijaya");

        Penerbit penerbit1 = new Penerbit("Bentang Pustaka", 2005);
        Penerbit penerbit2 = new Penerbit("Gramedia", 2016);
        Penerbit penerbit3 = new Penerbit("Republika", 2006);
        Penerbit penerbit4 = new Penerbit("Mizan", 2018);

        Kategori Novel = new Kategori("Novel");
        Kategori Fiksi = new Kategori("Fiksi");
        Kategori Motivasi = new Kategori("Motivasi");
        Kategori Sejarah = new Kategori("Sejarah");
        Kategori Teknologi = new Kategori("Teknologi");

        Buku[] Df_Buku = {
            new Buku("Laskar Pelangi",
            new Penulis[]{penulis1},
            new Penerbit[]{penerbit1},
            new Kategori[]{Novel, Fiksi}
            ),
            new Buku("Pemrograman Java Modern",
            new Penulis[]{penulis4, penulis5},
            new Penerbit[]{penerbit4},
            new Kategori[]{Teknologi}
            ),
            new Buku("Logika & Filsafat Modern",
            new Penulis[]{penulis1, penulis3},
            new Penerbit[]{penerbit1},
            new Kategori[]{Motivasi, Fiksi}
            ),
            new Buku("Tentang Kamu",
            new Penulis[]{penulis2},
            new Penerbit[]{penerbit2},
            new Kategori[]{Novel}
            ),
            new Buku("Filosofi Kopi",
            new Penulis[]{penulis3},
            new Penerbit[]{penerbit1},
            new Kategori[]{Fiksi}
            ),
            new Buku("Pengantar Sejarah Dunia",
            new Penulis[]{penulis4, penulis2},
            new Penerbit[]{penerbit3},
            new Kategori[]{Sejarah}
            ),
            new Buku("Negeri 5 Menara",
            new Penulis[]{penulis1},
            new Penerbit[]{penerbit2},
            new Kategori[]{Motivasi}
            ),
            new Buku("Sapiens: A Brief History of Humankind",
            new Penulis[]{penulis3},
            new Penerbit[]{penerbit3},
            new Kategori[]{Sejarah}
            )
        };

        System.out.println("=== DAFTAR BUKU PERPUSTAKAAN ===");
        System.out.println();

        for (Buku Daftar : Df_Buku) {
            Daftar.Tampilan();
        }
    }
}
