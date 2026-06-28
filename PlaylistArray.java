/*
 * Group 1 - Data Structure and Algorithm Analysis
 * Anggota Kelompok:
 * 1. AGUSTINA ROMAULI SINAGA // 2902786144
 * 2. FACHRYZAL AMRI // 2802542653
 * 3. HANIF AHMAD NURMAAJID // 2502080345
 * 4. KUKUH CHIHO MEHAGA BUKIT // 2802608132
 * 5. RAHMA SETIANINGSIH // 2902791371
 *
 * Tugas Kelompok 2: PlaylistArray.java
 */

import java.util.Scanner;

// Class Lagu digunakan untuk merepresentasikan objek lagu dalam playlist
class Lagu {
    private String judul;
    private String artis;
    private double durasi;

    // Constructor untuk menginisialisasi data lagu
    public Lagu(String judul, String artis, double durasi) {
        this.judul = judul;
        this.artis = artis;
        this.durasi = durasi;
    }

    // Getter untuk mengambil judul lagu
    public String getJudul() {
        return judul;
    }

    // Setter untuk mengubah judul lagu
    public void setJudul(String judul) {
        this.judul = judul;
    }

    // Getter untuk mengambil artis lagu
    public String getArtis() {
        return artis;
    }

    // Setter untuk mengubah artis lagu
    public void setArtis(String artis) {
        this.artis = artis;
    }

    // Getter untuk mengambil durasi lagu
    public double getDurasi() {
        return durasi;
    }

    // Setter untuk mengubah durasi lagu
    public void setDurasi(double durasi) {
        this.durasi = durasi;
    }

    // Method untuk menampilkan informasi lagu
    public void tampilkanInfo() {
        System.out.printf("%s - %s (%.2f menit)%n", judul, artis, durasi);
    }
}

// Parent class User
class User {
    protected String nama;

    // Constructor untuk mengisi nama user
    public User(String nama) {
        this.nama = nama;
    }

    // Method ini akan dioverride oleh Admin dan Member
    public void tampilkanAkses() {
        System.out.println("User memiliki akses umum.");
    }
}

// Class Admin mewarisi class User
class Admin extends User {

    // Constructor Admin
    public Admin(String nama) {
        super(nama);
    }

    // Polymorphism: akses Admin berbeda dari parent class User
    @Override
    public void tampilkanAkses() {
        System.out.println("Akses Admin: dapat melihat, menambah, menghapus, mencari, menghitung rata-rata, dan mengurutkan lagu.");
    }
}

// Class Member mewarisi class User
class Member extends User {

    // Constructor Member
    public Member(String nama) {
        super(nama);
    }

    // Polymorphism: akses Member berbeda dari parent class User
    @Override
    public void tampilkanAkses() {
        System.out.println("Akses Member: dapat melihat, mencari, menghitung rata-rata, dan mengurutkan lagu.");
    }
}

// Class utama untuk mengelola playlist menggunakan array
public class PlaylistArray {

    // Array statis untuk menyimpan maksimal 10 objek Lagu
    private Lagu[] playlist = new Lagu[10];

    // Variabel untuk menyimpan jumlah lagu yang sedang terisi
    private int jumlahLagu = 0;

    // Scanner untuk membaca input pengguna
    private Scanner input = new Scanner(System.in);

    // Constructor untuk mengisi data awal playlist
    public PlaylistArray() {
        playlist[0] = new Lagu("Beautiful Day", "Coldiac", 2.55);
        playlist[1] = new Lagu("Love Lesson No. 1", "Skyline", 4.06);
        playlist[2] = new Lagu("Gabriela", "KATSEYE", 3.17);
        jumlahLagu = 3;
    }

    // Traversal: menampilkan semua lagu dalam playlist
    public void tampilkanSemuaLagu() {
        System.out.println("\n=== DAFTAR LAGU ===");

        // Mengecek apakah playlist masih kosong
        if (jumlahLagu == 0) {
            System.out.println("Playlist masih kosong.");
            return;
        }

        // Loop untuk menelusuri seluruh elemen array yang terisi
        for (int i = 0; i < jumlahLagu; i++) {
            System.out.print((i + 1) + ". ");
            playlist[i].tampilkanInfo();
        }
    }

    // Insertion: menambahkan lagu baru ke posisi terakhir array
    public void tambahLagu() {
        System.out.println("\n=== TAMBAH LAGU BARU ===");

        // Mengecek apakah playlist sudah penuh
        if (jumlahLagu >= playlist.length) {
            System.out.println("Playlist penuh. Lagu tidak dapat ditambahkan.");
            return;
        }

        // Input judul lagu
        System.out.print("Masukkan judul lagu        : ");
        String judul = input.nextLine();

        // Input nama artis
        System.out.print("Masukkan artis             : ");
        String artis = input.nextLine();

        // Input durasi dibaca sebagai String agar bisa menerima koma atau titik
        System.out.print("Masukkan durasi (menit), contoh 3.45 atau 3,45: ");
        String durasiInput = input.nextLine().replace(',', '.');

        try {
            // Mengubah input durasi menjadi double
            double durasi = Double.parseDouble(durasiInput);

            // Validasi durasi
            if (durasi <= 0) {
                System.out.println("Durasi tidak valid. Durasi harus lebih dari 0 menit.");
                return;
            }

            // Menambahkan objek Lagu baru ke indeks kosong berikutnya
            playlist[jumlahLagu] = new Lagu(judul, artis, durasi);

            // Menambah jumlah lagu setelah insertion berhasil
            jumlahLagu++;

            System.out.println("Lagu berhasil ditambahkan!");

            // Menampilkan data terbaru
            tampilkanSemuaLagu();

        } catch (NumberFormatException e) {
            System.out.println("Input durasi tidak valid. Masukkan angka, contoh 3.45 atau 3,45.");
        }
    }

    // Deletion: menghapus lagu berdasarkan judul dan menggeser elemen array
    public void hapusLagu() {
        System.out.println("\n=== HAPUS LAGU BERDASARKAN JUDUL ===");

        // Mengecek apakah playlist kosong
        if (jumlahLagu == 0) {
            System.out.println("Playlist masih kosong.");
            return;
        }

        // Input judul lagu yang ingin dihapus
        System.out.print("Masukkan judul lagu yang ingin dihapus: ");
        String judulHapus = input.nextLine();

        int indeksHapus = -1;

        // Linear search untuk mencari indeks lagu yang ingin dihapus
        for (int i = 0; i < jumlahLagu; i++) {
            if (playlist[i].getJudul().equalsIgnoreCase(judulHapus)) {
                indeksHapus = i;
                break;
            }
        }

        // Jika tidak ditemukan, proses hapus dibatalkan
        if (indeksHapus == -1) {
            System.out.println("Lagu dengan judul \"" + judulHapus + "\" tidak ditemukan.");
            return;
        }

        // Menggeser elemen setelah indeks yang dihapus ke kiri
        for (int i = indeksHapus; i < jumlahLagu - 1; i++) {
            playlist[i] = playlist[i + 1];
        }

        // Mengosongkan elemen terakhir setelah pergeseran
        playlist[jumlahLagu - 1] = null;

        // Mengurangi jumlah lagu
        jumlahLagu--;

        System.out.println("Lagu berhasil dihapus!");

        // Menampilkan data terbaru
        tampilkanSemuaLagu();
    }

    // Searching: mencari lagu berdasarkan judul atau artis menggunakan linear search
    public void cariLagu() {
        System.out.println("\n=== CARI LAGU BERDASARKAN JUDUL ATAU ARTIS ===");

        // Mengecek apakah playlist kosong
        if (jumlahLagu == 0) {
            System.out.println("Playlist masih kosong.");
            return;
        }

        // Input keyword pencarian, bisa berupa judul lagu atau nama artis
        System.out.print("Masukkan judul lagu atau nama artis yang dicari: ");
        String keyword = input.nextLine();

        boolean ditemukan = false;

        // Linear search: mengecek lagu satu per satu dari array
        for (int i = 0; i < jumlahLagu; i++) {

            // Mengecek apakah keyword cocok dengan judul atau artis
            if (playlist[i].getJudul().equalsIgnoreCase(keyword) ||
                playlist[i].getArtis().equalsIgnoreCase(keyword)) {

                System.out.println("\nLagu ditemukan:");
                System.out.print((i + 1) + ". ");
                playlist[i].tampilkanInfo();

                ditemukan = true;
            }
        }

        // Jika lagu tidak ditemukan
        if (!ditemukan) {
            System.out.println("Lagu dengan judul atau artis \"" + keyword + "\" tidak ditemukan.");
        }
    }

    // Method untuk menghitung rata-rata durasi seluruh lagu
    public void hitungRataRataDurasi() {
        System.out.println("\n=== HITUNG RATA-RATA DURASI LAGU ===");

        // Mengecek apakah playlist masih kosong
        if (jumlahLagu == 0) {
            System.out.println("Playlist masih kosong.");
            return;
        }

        double totalDurasi = 0;

        // Menjumlahkan seluruh durasi lagu
        for (int i = 0; i < jumlahLagu; i++) {
            totalDurasi += playlist[i].getDurasi();
        }

        // Menghitung rata-rata durasi
        double rataRata = totalDurasi / jumlahLagu;

        System.out.printf("Rata-rata durasi lagu: %.2f menit%n", rataRata);
    }

    // Sorting: mengurutkan lagu berdasarkan durasi menggunakan Bubble Sort
    public void urutkanLaguBerdasarkanDurasi() {
        System.out.println("\n=== URUTKAN LAGU BERDASARKAN DURASI ===");
        System.out.println("Urutan: Pendek ke Panjang");

        // Jika lagu kurang dari 2, sorting tidak diperlukan
        if (jumlahLagu <= 1) {
            System.out.println("Jumlah lagu belum cukup untuk diurutkan.");
            return;
        }

        System.out.println("\nSebelum diurutkan:");
        tampilkanSemuaLagu();

        // Bubble Sort menggunakan dua loop bersarang
        for (int i = 0; i < jumlahLagu - 1; i++) {
            for (int j = 0; j < jumlahLagu - i - 1; j++) {

                // Jika durasi lagu saat ini lebih besar dari lagu setelahnya, tukar posisi
                if (playlist[j].getDurasi() > playlist[j + 1].getDurasi()) {
                    Lagu temp = playlist[j];
                    playlist[j] = playlist[j + 1];
                    playlist[j + 1] = temp;
                }
            }
        }

        System.out.println("\nSetelah diurutkan:");
        tampilkanSemuaLagu();
    }

    // Menu utama untuk memilih role
    public void menuUtama() {
        Admin admin = new Admin("Admin Playlist");
        Member member = new Member("Member Playlist");

        int pilihanRole;

        do {
            System.out.println("\n=== SISTEM MANAJEMEN PLAYLIST MUSIK: GROUP-01 ===");
            System.out.println("1. Masuk sebagai Admin");
            System.out.println("2. Masuk sebagai Member");
            System.out.println("3. Keluar");
            System.out.print("Pilih role: ");

            String roleInput = input.nextLine();

            try {
                pilihanRole = Integer.parseInt(roleInput);

                switch (pilihanRole) {
                    case 1:
                        if (menuAdmin(admin)) {
                            pilihanRole = 3;
                        }
                        break;

                    case 2:
                        if (menuMember(member)) {
                            pilihanRole = 3;
                        }
                        break;

                    case 3:
                        System.out.println("Program selesai.");
                        break;

                    default:
                        System.out.println("Pilihan tidak valid. Silakan pilih angka 1 sampai 3.");
                }

            } catch (NumberFormatException e) {
                pilihanRole = 0;
                System.out.println("Input role harus berupa angka.");
            }

        } while (pilihanRole != 3);
    }

    // Menu khusus Admin
    // Return true jika user memilih keluar program
    // Return false jika user hanya kembali ke menu utama
    public boolean menuAdmin(Admin admin) {
        int pilihan;

        do {
            System.out.println("\n=== MENU ADMIN ===");
            admin.tampilkanAkses();
            System.out.println("1. Lihat Daftar Lagu");
            System.out.println("2. Tambah Lagu Baru");
            System.out.println("3. Hapus Lagu Berdasarkan Judul");
            System.out.println("4. Cari Lagu Berdasarkan Judul atau Artis");
            System.out.println("5. Hitung Rata-rata Durasi Lagu");
            System.out.println("6. Urutkan Lagu Berdasarkan Durasi");
            System.out.println("7. Kembali");
            System.out.println("8. Keluar Program");
            System.out.print("Pilih menu: ");

            String menuInput = input.nextLine();

            try {
                pilihan = Integer.parseInt(menuInput);

                switch (pilihan) {
                    case 1:
                        tampilkanSemuaLagu();
                        break;

                    case 2:
                        tambahLagu();
                        break;

                    case 3:
                        hapusLagu();
                        break;

                    case 4:
                        cariLagu();
                        break;

                    case 5:
                        hitungRataRataDurasi();
                        break;

                    case 6:
                        urutkanLaguBerdasarkanDurasi();
                        break;

                    case 7:
                        System.out.println("Kembali ke menu utama.");
                        break;

                    case 8:
                        System.out.println("Program selesai.");
                        return true;

                    default:
                        System.out.println("Pilihan tidak valid. Silakan pilih angka 1 sampai 8.");
                }

            } catch (NumberFormatException e) {
                pilihan = 0;
                System.out.println("Input menu harus berupa angka.");
            }

        } while (pilihan != 7);

        return false;
    }

    // Menu khusus Member
    // Return true jika user memilih keluar program
    // Return false jika user hanya kembali ke menu utama
    public boolean menuMember(Member member) {
        int pilihan;

        do {
            System.out.println("\n=== MENU MEMBER ===");
            member.tampilkanAkses();
            System.out.println("1. Lihat Daftar Lagu");
            System.out.println("2. Cari Lagu Berdasarkan Judul atau Artis");
            System.out.println("3. Hitung Rata-rata Durasi Lagu");
            System.out.println("4. Urutkan Lagu Berdasarkan Durasi");
            System.out.println("5. Kembali");
            System.out.println("6. Keluar Program");
            System.out.print("Pilih menu: ");

            String menuInput = input.nextLine();

            try {
                pilihan = Integer.parseInt(menuInput);

                switch (pilihan) {
                    case 1:
                        tampilkanSemuaLagu();
                        break;

                    case 2:
                        cariLagu();
                        break;

                    case 3:
                        hitungRataRataDurasi();
                        break;

                    case 4:
                        urutkanLaguBerdasarkanDurasi();
                        break;

                    case 5:
                        System.out.println("Kembali ke menu utama.");
                        break;

                    case 6:
                        System.out.println("Program selesai.");
                        return true;

                    default:
                        System.out.println("Pilihan tidak valid. Silakan pilih angka 1 sampai 6.");
                }

            } catch (NumberFormatException e) {
                pilihan = 0;
                System.out.println("Input menu harus berupa angka.");
            }

        } while (pilihan != 5);

        return false;
    }

    // Method main sebagai titik awal program
    public static void main(String[] args) {
        PlaylistArray app = new PlaylistArray();
        app.menuUtama();
    }
}