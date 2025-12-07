public class KapalEksplorasi extends KendaraanGalaksi {

    private int modulScan;

    public KapalEksplorasi(String namaKendaraan, int kapasitasPenumpang, int modulScan){
        super(namaKendaraan, kapasitasPenumpang);
        this.modulScan = modulScan;
    }

    @Override
    public void aktifkanMesin() {
        if (getLevelEnergi() < 15){
            System.out.println("Energi tidak mencukupi untuk memulai ekspedisi!");
        }else {
            System.out.println("Kapal eksplorasi siap berangkat!");
        }
    }

    @Override
    public void jelajah(int jarak){
        int percentace = 2;
        int dikonsumsi = jarak * percentace;
        int newEnergi = getLevelEnergi() - dikonsumsi;
        if (newEnergi < 15) {
            System.out.println("Energi tidak mencukupi untuk menjelajah sejauh "+jarak+" km");
        }else {
            System.out.println("Kapal eksplorasi menjelajah sejauh " + jarak + " km.");
            setLevelEnergi(getLevelEnergi() - dikonsumsi);
        }
    }


    @Override
    public void isiEnergi(int jumlah) {
        int newEnergi = getLevelEnergi() + jumlah;
        if (newEnergi <= 100) {
            setLevelEnergi(newEnergi);
            System.out.println("Kapal Eksplorasi mengisi energi sebanyak "+jumlah+" | Energi saat ini: "+getLevelEnergi());
        }else if (newEnergi > 100){
            int sisa = Math.abs(100-newEnergi);
            System.out.println("Energi sudah full, sisa energi tak terpakai: "+sisa);
        }
    }

    void scanPlanet(String namaPlanet){
        System.out.println("Melakukan scan pada planet "+namaPlanet+" dengan modul level "+modulScan+".");
    }
}
