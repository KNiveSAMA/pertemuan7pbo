package per7dua;

public class utama {
    public static void main(String[] args) {
        double panjang=10,lebar=5;
        PersegiPanjang pp = new PersegiPanjang(panjang, lebar);

        double keliling = pp.hitungKeliling();
        System.out.println("Panjang = "+panjang);
        System.out.println("Lebar   = "+lebar);
        System.out.println("Keliling Persegi Panjang: " + keliling);
    }
}
