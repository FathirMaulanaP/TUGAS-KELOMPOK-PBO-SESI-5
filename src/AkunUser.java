public class AkunUser {
    protected double saldoPinjaman;

    public void tambahPinjaman(double jumlah) {
        if (jumlah > 0) {
            saldoPinjaman += jumlah;
        } else {
            System.out.println("Jumlah pinjaman tidak valid!");
        }
    }

    public void bayarCicilan(double jumlah) {
        if (jumlah > 0 && jumlah <= saldoPinjaman) {
            saldoPinjaman -= jumlah;
        } else {
            System.out.println("Pembayaran tidak valid!");
        }
    }

    public double getSaldoPinjaman() {
        return saldoPinjaman;
    }
}