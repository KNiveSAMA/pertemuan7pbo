package per7enam;

public class Civitas {
    String nama;
    String status;

    public Civitas(String nama, String status) {
        this.nama = nama;
        this.status = status;
    }

    public void tampilkanInfo() {
        System.out.println("Nama   : " + nama);
        System.out.println("Status : " + status);
    }
}

