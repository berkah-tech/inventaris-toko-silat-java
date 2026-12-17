import java.io.*;
import java.util.*;

// Model Data sesuai gambar CRUD 4
class Supplier {
    String supplierId, supplierName, contactPerson, address, suppliedCategory;

    public Supplier(String id, String name, String cp, String addr, String category) {
        this.supplierId = id;
        this.supplierName = name;
        this.contactPerson = cp;
        this.address = addr;
        this.suppliedCategory = category;
    }

    @Override
    public String toString() {
        return supplierId + "|" + supplierName + "|" + contactPerson + "|" + address + "|" + suppliedCategory;
    }
}

public class ManajemenSupplierSilat {
    static final String FILE_NAME = "data_supplier.txt";
    static List<Supplier> daftarSupplier = new ArrayList<>();
    static Scanner input = new Scanner(System.in);

    public static void main(String[] args) {
        muatDataDariFile();
        int pilihan;

        do {
            System.out.println("\n=== CRUD 4: MANAJEMEN SUPPLIER PERALATAN ===");
            System.out.println("1. Daftar Supplier Baru (Create)");
            System.out.println("2. Lihat Daftar Vendor (Read + Sorting A-Z)");
            System.out.println("3. Perbarui Kontak/Alamat (Update)");
            System.out.println("4. Hapus Supplier (Delete)");
            System.out.println("5. Keluar");
            System.out.print("Pilih Menu: ");
            
            try {
                pilihan = Integer.parseInt(input.nextLine());
            } catch (Exception e) { pilihan = 0; }

            switch (pilihan) {
                case 1 -> tambahSupplier();
                case 2 -> tampilkanSupplier();
                case 3 -> updateSupplier();
                case 4 -> hapusSupplier();
                case 5 -> System.out.println("Sistem ditutup. Data tersimpan.");
                default -> System.out.println("Pilihan tidak valid!");
            }
        } while (pilihan != 5);
    }

    // CREATE: Mendaftarkan supplier baru
    static void tambahSupplier() {
        System.out.print("Supplier ID : "); String id = input.nextLine();
        System.out.print("Nama Supplier/Vendor: "); String nama = input.nextLine();
        System.out.print("Contact Person/Marketing: "); String cp = input.nextLine();
        System.out.print("Alamat Vendor: "); String alamat = input.nextLine();
        System.out.print("Kategori Pasokan (misal: Spesialis Senjata): "); String kat = input.nextLine();

        daftarSupplier.add(new Supplier(id, nama, cp, alamat, kat));
        simpanKeFile();
        System.out.println("Supplier berhasil didaftarkan!");
    }

    // READ: Melihat daftar dengan fitur SORTING
    static void tampilkanSupplier() {
        if (daftarSupplier.isEmpty()) {
            System.out.println("Belum ada supplier yang terdaftar.");
            return;
        }

        // FITUR SORTING: Mengurutkan Nama Supplier dari A ke Z
        daftarSupplier.sort(Comparator.comparing(s -> s.supplierName.toLowerCase()));

        System.out.println("\n--- DAFTAR VENDOR PENYEDIA ALAT SILAT (Terurut A-Z) ---");
        System.out.printf("%-10s | %-20s | %-15s | %-20s | %-15s\n", 
                          "ID", "NAMA VENDOR", "CONTACT", "ALAMAT", "KATEGORI");
        System.out.println("---------------------------------------------------------------------------------------------------");
        for (Supplier s : daftarSupplier) {
            System.out.printf("%-10s | %-20s | %-15s | %-20s | %-15s\n", 
                              s.supplierId, s.supplierName, s.contactPerson, s.address, s.suppliedCategory);
        }
    }

    // UPDATE: Memperbarui alamat atau nomor kontak
    static void updateSupplier() {
        System.out.print("Masukkan ID Supplier yang akan diupdate: ");
        String id = input.nextLine();
        for (Supplier s : daftarSupplier) {
            if (s.supplierId.equalsIgnoreCase(id)) {
                System.out.print("Alamat Baru: "); s.address = input.nextLine();
                System.out.print("Kontak Baru: "); s.contactPerson = input.nextLine();
                simpanKeFile();
                System.out.println("Data vendor berhasil diperbarui!");
                return;
            }
        }
        System.out.println("ID Supplier tidak ditemukan.");
    }

    // DELETE: Menghapus data vendor yang tidak memenuhi standar
    static void hapusSupplier() {
        System.out.print("Masukkan ID Supplier yang akan dihapus: ");
        String id = input.nextLine();
        if (daftarSupplier.removeIf(s -> s.supplierId.equalsIgnoreCase(id))) {
            simpanKeFile();
            System.out.println("Data supplier berhasil dihapus.");
        } else {
            System.out.println("ID tidak ditemukan.");
        }
    }

    // FILE HANDLING
    static void simpanKeFile() {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(FILE_NAME))) {
            for (Supplier s : daftarSupplier) {
                bw.write(s.toString());
                bw.newLine();
            }
        } catch (IOException e) { System.out.println("Gagal menyimpan data."); }
    }

    static void muatDataDariFile() {
        File f = new File(FILE_NAME);
        if (!f.exists()) return;
        try (BufferedReader br = new BufferedReader(new FileReader(f))) {
            String baris;
            while ((baris = br.readLine()) != null) {
                String[] d = baris.split("\\|");
                if (d.length == 5) {
                    daftarSupplier.add(new Supplier(d[0], d[1], d[2], d[3], d[4]));
                }
            }
        } catch (Exception e) { System.out.println("Gagal memuat data."); }
    }
}