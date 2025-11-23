class Mahasiswa1 {
    String nama;
    int npm;

    void tampil() {
        System.out.println("Nama: " + nama);
        System.out.println("NPM : " + npm);
    }
}

public class soal1 {
    public static void main(String[] args) {
        Mahasiswa1 mhs = new Mahasiswa1();
        mhs.nama = "Zacky";
        mhs.npm = 12345;
        mhs.tampil();
    }
}
