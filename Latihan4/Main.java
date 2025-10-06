public class Main {
    public static void main(String[] args) {
        // Polymorphism: dari abstract class
        Minuman[] menu = {
            new Kopi("Kopi Kenangan", 18000),
            new Teh("Teh Tarik Sayang", 15000),
            new Coklat("Coklat Galau", 20000)
        };

        System.out.println("=== Menu Caffè Kenangan ===");
        for (Minuman m : menu) {                
            m.tampilkanInfo(); // dari abstract class
            m.pesan();         // dari interface
            m.buat();          // override di masing2 class
            System.out.println();
        }
    }
}
