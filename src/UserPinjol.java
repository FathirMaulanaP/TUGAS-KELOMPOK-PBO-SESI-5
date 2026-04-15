public class UserPinjol extends Pinjaman implements DaftarUser {

    private String nama;
    private String noHP;

    @Override
    public void setNama(String nama) {
        this.nama = nama;
    }

    @Override
    public void setNoHP(String nohp) {
        this.noHP = nohp;
    }

    @Override
    public void tampilDataUser() {
        System.out.println("Nama User   : " + nama);
        System.out.println("No HP       : " + noHP);
        System.out.println("Saldo Hutang: " + saldoPinjaman);
    }

    @Override
    public void hitungBunga(double persen) {
        bunga = saldoPinjaman * (persen / 100);
        saldoPinjaman += bunga;
    }
}