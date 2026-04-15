public class Main {
    public static void main(String[] args) {

        UserPinjol user1 = new UserPinjol();

        user1.setNama("Fathir Putra");
        user1.setNoHP("081234567890");

        // User pinjam uang
        user1.tambahPinjaman(500000);

        // Hitung bunga 10%
        user1.hitungBunga(10);

        // User bayar cicilan
        user1.bayarCicilan(100000);

        // tampilkan data user
        user1.tampilDataUser();

        // lihat total pinjaman
        user1.lihatTotalPinjaman();
    }
}