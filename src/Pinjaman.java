public abstract class Pinjaman extends AkunUser {
    protected double bunga;

    public abstract void hitungBunga(double persen);

    public void lihatTotalPinjaman() {
        System.out.println("Total Pinjaman (termasuk bunga): " + saldoPinjaman);
    }
}