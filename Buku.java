package Peminjaman;

public class Buku {
    String Judul;
    Penulis[] Df_Penulis;
    Penerbit[] Df_Penerbit;
    Kategori[] Df_Kategori;

    Buku(String judul, Penulis[] df_penulis, Penerbit[] df_penerbit, Kategori[] df_kategori) {
        Judul = judul;
        Df_Penulis = df_penulis;
        Df_Penerbit = df_penerbit;
        Df_Kategori = df_kategori;
    }

    public void Tampilan() {
        System.out.println("Judul: " + Judul);
        System.out.print("Penulis: ");
        for (int i = 0; i < Df_Penulis.length; i++) {
            System.out.print(Df_Penulis[i].Nama_Penulis);
            if (i < Df_Penulis.length - 1) System.out.print(", ");
        }
        System.out.println();
        System.out.print("Penerbit: ");
        for (int i = 0; i < Df_Penerbit.length; i++) {
            System.out.print(Df_Penerbit[i].Nama_Penerbit + " (" + Df_Penerbit[i].TahunTerbit + ")");
            if (i < Df_Penerbit.length - 1) System.out.print(", ");
        }
        System.out.println();
        System.out.print("Kategori: ");
        for (int i = 0; i < Df_Kategori.length; i++) {
            System.out.print(Df_Kategori[i].Nama_Kategori);
            if (i < Df_Kategori.length - 1) System.out.print(", ");
        }
        System.out.println();
        System.out.println();
    }
}
