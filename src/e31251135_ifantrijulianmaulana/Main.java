package e31251135_ifantrijulianmaulana;

public class Main {
    
    public static void main(String[] args) {
        
        Persegi p = new Persegi();
        Lingkaran l =  new Lingkaran();
        Segitiga s = new Segitiga();
        
        System.out.println("Luas Persegi = " + p.luas());
        System.out.println("Keliling Persegi = " + p.keliling());

        System.out.println("Luas Lingkaran = " + l.luas());
        System.out.println("Keliling Lingkaran = " + l.keliling());

        System.out.println("Luas Segitiga = " + s.luas());
        System.out.println("Keliling Segitiga = " + s.keliling());
        
    }
    
}