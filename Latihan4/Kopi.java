public class Kopi extends Minuman {
    public Kopi(String nama, double harga) {
        super(nama, harga);
    }

    @Override
    public void buat() {
        System.out.println("Sedang membuat kopi " + nama + "...");
    }

    @Override
    public void pesan() {
        System.out.println("Pesanan kopi " + nama + " diterima.");
    }
}
