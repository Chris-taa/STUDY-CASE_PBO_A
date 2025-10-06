public class Coklat extends Minuman {
    public Coklat(String nama, double harga) {
        super(nama, harga);
    }

    @Override
    public void buat() {
        System.out.println("Sedang membuat coklat " + nama + "...");
    }

    @Override
    public void pesan() {
        System.out.println("Pesanan coklat " + nama + " diterima.");
    }
}
