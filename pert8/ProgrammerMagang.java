public class ProgrammerMagang implements KaryawanKontrak, AksesSistem {

    private String nama;
    private double gajiPerJam;
    private String pinRahasia;
    private boolean sedangLogin = false;

    public ProgrammerMagang(String nama, double gajiPerJam, String pinRahasia) {
        this.nama = nama;
        this.gajiPerJam = gajiPerJam;
        this.pinRahasia = pinRahasia;
    }

    public String getNama() {
        return nama;
    }

    @Override
    public double hitungGaji(int jamKerja) {;
        return (jamKerja * gajiPerJam);
    }

    @Override
    public void perpanjangKontrak(int durasiBulan) {
        System.out.printf("Kontrak diperpanjang "+durasiBulan+" bulan\n");
    }

    @Override
    public String getStatusCuti() {
        return "Tersedia 5 hari";
    }

    @Override
    public void login(String pin) {
        if(pinRahasia.equals(pin)) {
            sedangLogin = true;
            System.out.println("Login Berhasil. Selamat Datang, " + nama);
        } else {
            System.out.println("Login Gagal: PIN Salah");
        }
    }

    @Override
    public void logout() {
        sedangLogin = false;
        System.out.println(nama+" Berhasil Login");
    }

    @Override
    public String getRoleAkses() {
        return "Magang IT";
    }
}
