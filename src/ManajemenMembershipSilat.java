import java.io.*;
import java.util.*;

class Anggota {
    String id, nama, telepon, email;

    public Anggota(String id, String nama, String telepon, String email) {
        this.id = id;
        this.nama = nama;
        this.telepon = telepon;
        this.email = email;
    }

    @Override
    public String toString() {
        return id + "," + nama + "," + telepon + "," + email;
    }
}

public class ManajemenMembershipSilat {
    static final String FILE_NAME = "anggota.txt";
    static List<Anggota> daftarAnggota = new ArrayList<>();
    static Scanner input = new Scanner(System.in);

    public static void main(String[] args) {
        muatDataDariFile(); // Load data saat program baru dibuka
        int pilihan;

        do {
            System.out.println("\n--- CRUD MANAJEMEN KONTAK MEMBERSHIP SILAT ---");
            System.out.println("1. Tambah Anggota (Create)");
            System.out.println("2. Lihat Daftar Anggota (Read + Sorting)");
            System.out.println("3. Update Data Anggota");
            System.out.println("4. Hapus Anggota (Delete)");
            System.out.println("5. Keluar");
            System.out.print("Pilih menu: ");
            
            try {
                pilihan = Integer.parseInt(input.nextLine());
            } catch (NumberFormatException e) {
                pilihan = 0;
            }

            switch (pilihan) {
                case 1 -> tambahAnggota();
                case 2 -> tampilkanAnggota();
                case 3 -> updateAnggota();
                case 4 -> hapusAnggota();
                case 5 -> System.out.println("Keluar program...");
                default -> System.out.println("Pilihan tidak valid!");
            }
        } while (pilihan != 5);
    }

    // --- FITUR CRUD ---

    static void tambahAnggota() {
        System.out.print("ID Member: "); String id = input.nextLine();
        System.out.print("Nama Member: "); String nama = input.nextLine();
        System.out.print("No Telepon: "); String telp = input.nextLine();
        System.out.print("Email: "); String email = input.nextLine();
        
        daftarAnggota.add(new Anggota(id, nama, telp, email));
        simpanDataKeFile(); // Simpan otomatis
        System.out.println("Anggota berhasil ditambahkan dan disimpan!");
    }

    static void tampilkanAnggota() {
        if (daftarAnggota.isEmpty()) {
            System.out.println("Data kosong.");
            return;
        }

        daftarAnggota.sort(Comparator.comparing(a -> a.nama.toLowerCase()));

        System.out.println("\n--- DAFTAR ANGGOTA (Terurut A-Z) ---");
        System.out.printf("%-10s | %-20s | %-15s | %-20s\n", "ID", "NAMA", "TELEPON", "EMAIL");
        System.out.println("---------------------------------------------------------------------------");
        for (Anggota a : daftarAnggota) {
            System.out.printf("%-10s | %-20s | %-15s | %-20s\n", a.id, a.nama, a.telepon, a.email);
        }
    }

    static void updateAnggota() {
        System.out.print("Masukkan ID Member yang akan diupdate: ");
        String id = input.nextLine();
        for (Anggota a : daftarAnggota) {
            if (a.id.equalsIgnoreCase(id)) {
                System.out.print("Nama Baru: "); a.nama = input.nextLine();
                System.out.print("No Telp Baru: "); a.telepon = input.nextLine();
                System.out.print("Email Baru: "); a.email = input.nextLine();
                simpanDataKeFile(); // Simpan otomatis
                System.out.println("Data berhasil diperbarui!");
                return;
            }
        }
        System.out.println("ID tidak ditemukan.");
    }

    static void hapusAnggota() {
        System.out.print("Masukkan ID Member yang akan dihapus: ");
        String id = input.nextLine();
        if (daftarAnggota.removeIf(a -> a.id.equalsIgnoreCase(id))) {
            simpanDataKeFile(); // Simpan otomatis
            System.out.println("Anggota berhasil dihapus.");
        } else {
            System.out.println("ID tidak ditemukan.");
        }
    }

    // --- FILE HANDLING (Inti dari Penyimpanan) ---

    static void simpanDataKeFile() {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_NAME))) {
            for (Anggota a : daftarAnggota) {
                writer.write(a.toString());
                writer.newLine();
            }
        } catch (IOException e) {
            System.out.println("Gagal menyimpan data ke file: " + e.getMessage());
        }
    }

    static void muatDataDariFile() {
        File file = new File(FILE_NAME);
        if (!file.exists()) return;

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            daftarAnggota.clear(); // Bersihkan list sebelum memuat
            while ((line = reader.readLine()) != null) {
                String[] data = line.split(",");
                if (data.length == 4) {
                    daftarAnggota.add(new Anggota(data[0], data[1], data[2], data[3]));
                }
            }
        } catch (IOException e) {
            System.out.println("Gagal memuat data: " + e.getMessage());
        }
    }
}