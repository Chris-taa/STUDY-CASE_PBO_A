public class Teh extends Minuman {
    public Teh(String nama, double harga) {
        super(nama, harga);
    }

    @Override
    public void buat() {
        System.out.println("Sedang menyeduh teh " + nama + "...");
    }

    @Override
    public void pesan() {
        System.out.println("Pesanan teh " + nama + " diterima.");
    }
}
