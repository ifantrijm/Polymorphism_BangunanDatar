package e31251135_ifantrijulianmaulana;

public class Segitiga extends BangunDatar{
    
    int alas = 6;
    int tinggi = 8;
    
    double luas() {
        return 0.5 * alas * tinggi;
    }
    
    double keliling() {
        return alas + tinggi + 10;
    }
    
}
