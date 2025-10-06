public abstract class Minuman implements DapatDipesan {
    protected String nama;
    protected double harga;

    public Minuman(String nama, double harga) {
        this.nama = nama;
        this.harga = harga;
    }

    public String getNama() { return nama; }
    public double getHarga() { return harga; }

    public void tampilkanInfo() {
        System.out.println(nama + " - Rp" + harga);
    }

    // abstract method
    public abstract void buat();
}
