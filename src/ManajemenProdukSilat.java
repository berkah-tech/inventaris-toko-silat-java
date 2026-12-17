import java.io.*;
import java.util.*;

class Produk {
    String id, nama, kategori, ukuran;
    double harga;
    int stok;

    public Produk(String id, String nama, String kategori, String ukuran, double harga, int stok) {
        this.id = id;
        this.nama = nama;
        this.kategori = kategori;
        this.ukuran = ukuran;
        this.harga = harga;
        this.stok = stok;
    }

    @Override
    public String toString() {
        return id + "|" + nama + "|" + kategori + "|" + ukuran + "|" + harga + "|" + stok;
    }
}

public class ManajemenProdukSilat {
    static final String FILE_NAME = "inventaris_produk.txt";
    static List<Produk> daftarProduk = new ArrayList<>();
    static Scanner input = new Scanner(System.in);

    public static void main(String[] args) {
        muatData();
        int pilihan;

        do {
            System.out.println("\n=== SISTEM INVENTARIS PERALATAN SILAT ===");
            System.out.println("1. Tambah Produk (Create)");
            System.out.println("2. Lihat Semua Produk (Read + Sort A-Z)");
            System.out.println("3. Cari Berdasarkan Kategori (Filter)");
            System.out.println("4. Update Harga/Stok");
            System.out.println("5. Hapus Produk");
            System.out.println("6. Keluar");
            System.out.print("Pilih Menu: ");
            
            try {
                pilihan = Integer.parseInt(input.nextLine());
            } catch (Exception e) { pilihan = 0; }

            switch (pilihan) {
                case 1 -> tambahProduk();
                case 2 -> tampilkanProduk(daftarProduk, "SEMUA PRODUK");
                case 3 -> filterKategori();
                case 4 -> updateProduk();
                case 5 -> hapusProduk();
                case 6 -> System.out.println("Data tersimpan. Sampai jumpa!");
            }
        } while (pilihan != 6);
    }

    // --- FITUR FILTER ---
    static void filterKategori() {
        System.out.print("Masukkan Kategori yang dicari (Seragam/Alat Tanding/Senjata): ");
        String cari = input.nextLine();
        List<Produk> hasilFilter = new ArrayList<>();

        for (Produk p : daftarProduk) {
            if (p.kategori.equalsIgnoreCase(cari)) {
                hasilFilter.add(p);
            }
        }

        if (hasilFilter.isEmpty()) {
            System.out.println("Tidak ada produk di kategori tersebut.");
        } else {
            tampilkanProduk(hasilFilter, "KATEGORI: " + cari.toUpperCase());
        }
    }

    // --- FITUR UTAMA ---
    static void tambahProduk() {
        System.out.print("ID Produk: "); String id = input.nextLine();
        System.out.print("Nama Produk: "); String nama = input.nextLine();
        System.out.print("Kategori: "); String kat = input.nextLine();
        System.out.print("Ukuran: "); String size = input.nextLine();
        System.out.print("Harga: "); double harga = Double.parseDouble(input.nextLine());
        System.out.print("Jumlah Stok: "); int stok = Integer.parseInt(input.nextLine());

        daftarProduk.add(new Produk(id, nama, kat, size, harga, stok));
        simpanData();
        System.out.println("Berhasil disimpan!");
    }

    static void tampilkanProduk(List<Produk> list, String judul) {
        if (list.isEmpty()) {
            System.out.println("Data kosong.");
            return;
        }

        // Sorting otomatis berdasarkan nama
        list.sort(Comparator.comparing(p -> p.nama.toLowerCase()));

        System.out.println("\n--- " + judul + " ---");
        System.out.printf("%-8s | %-20s | %-15s | %-10s | %-10s | %-5s\n", 
                          "ID", "NAMA", "KATEGORI", "UKURAN", "HARGA", "STOK");
        System.out.println("----------------------------------------------------------------------------------");
        for (Produk p : list) {
            System.out.printf("%-8s | %-20s | %-15s | %-10s | %-10.0f | %-5d\n", 
                              p.id, p.nama, p.kategori, p.ukuran, p.harga, p.stok);
        }
    }

    static void updateProduk() {
        System.out.print("ID Produk yang diupdate: ");
        String id = input.nextLine();
        for (Produk p : daftarProduk) {
            if (p.id.equalsIgnoreCase(id)) {
                System.out.print("Harga Baru: "); p.harga = Double.parseDouble(input.nextLine());
                System.out.print("Stok Baru: "); p.stok = Integer.parseInt(input.nextLine());
                simpanData();
                System.out.println("Update berhasil!");
                return;
            }
        }
        System.out.println("ID tidak ditemukan.");
    }

    static void hapusProduk() {
        System.out.print("ID Produk yang dihapus: ");
        String id = input.nextLine();
        if (daftarProduk.removeIf(p -> p.id.equalsIgnoreCase(id))) {
            simpanData();
            System.out.println("Produk dihapus.");
        } else {
            System.out.println("ID tidak ditemukan.");
        }
    }

    // --- PERSISTENCE ---
    static void simpanData() {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(FILE_NAME))) {
            for (Produk p : daftarProduk) {
                bw.write(p.toString());
                bw.newLine();
            }
        } catch (IOException e) { e.printStackTrace(); }
    }

    static void muatData() {
        File f = new File(FILE_NAME);
        if (!f.exists()) return;
        try (BufferedReader br = new BufferedReader(new FileReader(f))) {
            String b;
            while ((b = br.readLine()) != null) {
                String[] d = b.split("\\|");
                if (d.length == 6) {
                    daftarProduk.add(new Produk(d[0], d[1], d[2], d[3], Double.parseDouble(d[4]), Integer.parseInt(d[5])));
                }
            }
        } catch (Exception e) { e.printStackTrace(); }
    }
}