import java.io.*;
import java.util.*;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

class Penjualan {
    String salesId, memberName, purchasedItem;
    LocalDate saleDate; // Menggunakan LocalDate untuk sorting yang akurat
    double totalPayment;
    
    // Formatter untuk mengubah String ke Tanggal dan sebaliknya (format: DD-MM-YYYY)
    static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("dd-MM-yyyy");

    public Penjualan(String salesId, String memberName, String purchasedItem, String saleDateStr, double totalPayment) {
        this.salesId = salesId;
        this.memberName = memberName;
        this.purchasedItem = purchasedItem;
        this.saleDate = LocalDate.parse(saleDateStr, FORMATTER);
        this.totalPayment = totalPayment;
    }

    @Override
    public String toString() {
        return salesId + "|" + memberName + "|" + purchasedItem + "|" + saleDate.format(FORMATTER) + "|" + totalPayment;
    }
}

public class SistemPenjualanSilat {
    static final String FILE_NAME = "laporan_penjualan.txt";
    static List<Penjualan> daftarPenjualan = new ArrayList<>();
    static Scanner input = new Scanner(System.in);

    public static void main(String[] args) {
        muatData();
        int pilihan;

        do {
            System.out.println("\n=== CRUD 3: PENCATATAN DATA PENJUALAN ===");
            System.out.println("1. Catat Transaksi Baru (Create)");
            System.out.println("2. Lihat Riwayat Penjualan (Read + Sort by Date)");
            System.out.println("3. Koreksi Transaksi (Update)");
            System.out.println("4. Hapus Catatan Transaksi (Delete)");
            System.out.println("5. Keluar");
            System.out.print("Pilih menu: ");
            
            try {
                pilihan = Integer.parseInt(input.nextLine());
            } catch (Exception e) { pilihan = 0; }

            switch (pilihan) {
                case 1 -> tambahPenjualan();
                case 2 -> tampilkanPenjualan();
                case 3 -> updatePenjualan();
                case 4 -> hapusPenjualan();
                case 5 -> System.out.println("Sistem ditutup. Data tersimpan.");
                default -> System.out.println("Pilihan tidak valid.");
            }
        } while (pilihan != 5);
    }

    // CREATE: Mencatat transaksi baru
    static void tambahPenjualan() {
        try {
            System.out.print("Sales ID: "); String id = input.nextLine();
            System.out.print("Nama Pembeli (Member): "); String member = input.nextLine();
            System.out.print("Barang yang dibeli: "); String item = input.nextLine();
            System.out.print("Tanggal (DD-MM-YYYY, contoh: 16-01-2026): "); String dateStr = input.nextLine();
            System.out.print("Total Bayar: "); double total = Double.parseDouble(input.nextLine());

            daftarPenjualan.add(new Penjualan(id, member, item, dateStr, total));
            simpanData();
            System.out.println("Transaksi berhasil dicatat!");
        } catch (Exception e) {
            System.out.println("Gagal menambah data. Pastikan format tanggal (DD-MM-YYYY) dan harga benar.");
        }
    }

    // READ: Melihat riwayat dengan FITUR SORTING BERDASARKAN WAKTU
    static void tampilkanPenjualan() {
        if (daftarPenjualan.isEmpty()) {
            System.out.println("Belum ada riwayat transaksi.");
            return;
        }

        // FITUR SORTING: Berdasarkan Tanggal (Terbaru ke Terlama)
        daftarPenjualan.sort((a, b) -> b.saleDate.compareTo(a.saleDate));

        System.out.println("\n--- LAPORAN PENJUALAN (Urut Berdasarkan Waktu Terbaru) ---");
        System.out.printf("%-10s | %-15s | %-20s | %-12s | %-15s\n", 
                          "ID SALES", "MEMBER", "BARANG", "TANGGAL", "TOTAL BAYAR");
        System.out.println("-----------------------------------------------------------------------------------");
        for (Penjualan p : daftarPenjualan) {
            System.out.printf("%-10s | %-15s | %-20s | %-12s | Rp %-12.2f\n", 
                              p.salesId, p.memberName, p.purchasedItem, p.saleDate.format(Penjualan.FORMATTER), p.totalPayment);
        }
    }

    // UPDATE: Mengoreksi data
    static void updatePenjualan() {
        System.out.print("Masukkan ID Sales yang akan dikoreksi: ");
        String id = input.nextLine();
        for (Penjualan p : daftarPenjualan) {
            if (p.salesId.equalsIgnoreCase(id)) {
                try {
                    System.out.print("Koreksi Barang: "); p.purchasedItem = input.nextLine();
                    System.out.print("Koreksi Total Bayar: "); p.totalPayment = Double.parseDouble(input.nextLine());
                    simpanData();
                    System.out.println("Data transaksi berhasil diperbarui!");
                } catch (Exception e) {
                    System.out.println("Input tidak valid.");
                }
                return;
            }
        }
        System.out.println("ID Sales tidak ditemukan.");
    }

    // DELETE: Menghapus data
    static void hapusPenjualan() {
        System.out.print("Masukkan ID Sales yang akan dihapus: ");
        String id = input.nextLine();
        if (daftarPenjualan.removeIf(p -> p.salesId.equalsIgnoreCase(id))) {
            simpanData();
            System.out.println("Catatan transaksi telah dihapus.");
        } else {
            System.out.println("ID tidak ditemukan.");
        }
    }

    // FILE HANDLING
    static void simpanData() {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(FILE_NAME))) {
            for (Penjualan p : daftarPenjualan) {
                bw.write(p.toString());
                bw.newLine();
            }
        } catch (IOException e) { System.out.println("Gagal simpan file."); }
    }

    static void muatData() {
        File f = new File(FILE_NAME);
        if (!f.exists()) return;
        try (BufferedReader br = new BufferedReader(new FileReader(f))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] d = line.split("\\|");
                if (d.length == 5) {
                    daftarPenjualan.add(new Penjualan(d[0], d[1], d[2], d[3], Double.parseDouble(d[4])));
                }
            }
        } catch (Exception e) { System.out.println("Gagal muat data."); }
    }
}