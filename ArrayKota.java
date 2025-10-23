public class ArrayKota {
    public class TampilNamaKota {

    public void main(String[] args) {
    } {
        // 1. Deklarasi dan inisialisasi array of String untuk 7 nama kota
        String[] namaKota = {
            "Jakarta", 
            "Surabaya", 
            "Bandung", 
            "Medan", 
            "Semarang", 
            "Palembang", 
            "Makassar"
        };

        // 2. Tampilkan judul
        System.out.println("=================================");
        System.out.println("  Daftar 7 Nama Kota di Indonesia");
        System.out.println("=================================");

        // 3. Tampilkan semua nama kota menggunakan perulangan for
        // Perulangan akan berjalan dari indeks 0 hingga panjang array - 1
        for (int i = 0; i < namaKota.length; i++) {
            // Tampilkan indeks (dimulai dari 1 agar lebih mudah dibaca) dan nama kota
            System.out.println((i + 1) + ". " + namaKota[i]);
        }

        System.out.println("=================================");
    }
}
}