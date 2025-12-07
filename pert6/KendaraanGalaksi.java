public abstract class KendaraanGalaksi {
    private String namaKendaraan;
    private int levelEnergi = 100;
    private int kapasitasPenumpang;

    public KendaraanGalaksi(String namaKendaraan, int kapasitasPenumpang){
        this.namaKendaraan = namaKendaraan;
        this.kapasitasPenumpang = kapasitasPenumpang;
    }

    public String getNamaKendaraan(){
        return namaKendaraan;
    }
    public int getLevelEnergi(){
        return levelEnergi;
    }
    public int getKapasitasPenumpang(){
        return kapasitasPenumpang;
    }

    public void setLevelEnergi(int levelEnergi){
        this.levelEnergi = levelEnergi;
    }

    void tampilStatus(){
        System.out.println(namaKendaraan+ " | Energi: " +levelEnergi+ "% | Kapasitas: " +kapasitasPenumpang+ " orang");
    }

    abstract void aktifkanMesin();
    abstract void jelajah(int jarak);
    abstract void isiEnergi(int jumlah);
}