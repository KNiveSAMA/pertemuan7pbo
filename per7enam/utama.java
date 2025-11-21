package per7enam;

public class utama {
    public static void main(String[] args) {

        Dosen dsn = new Dosen("Pak Tarlahh SayaSibuk");
        Mahasiswa mhs = new Mahasiswa("Freddy Fradbear");
        Staff stf = new Staff("Ibu Oguri Ship");

        System.out.println("--- DATA CIVITAS AKADEMIKA FT ---");
        dsn.tampilkanInfo();
        System.out.println();

        mhs.tampilkanInfo();
        System.out.println();

        stf.tampilkanInfo();
    }
}