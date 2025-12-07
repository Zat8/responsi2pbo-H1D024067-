public class PesawatTempur extends KendaraanGalaksi {
    private int jumlahRudal;

    public PesawatTempur(String namaKendaraan, int kapasitasPenumpang, int jumlahRudal) {
        super(namaKendaraan, kapasitasPenumpang);
        this.jumlahRudal = jumlahRudal;
    }

    @Override
    public void aktifkanMesin() {
        if (getLevelEnergi() <20){
            System.out.println("Energi terlalu rendah! Mesin tidak dapat diaktifkan.");
        }else{
            System.out.println("Mesin pesawat tempur diaktifkan.");
        }
    }

    @Override
    public void jelajah(int jarak) {
        int percentace = 3;
        int dikonsumsi = jarak * percentace;
        int newEnergi = getLevelEnergi() - dikonsumsi;
        if (newEnergi < 20) {
            System.out.println("Energi tidak mencukupi untuk menjelajah sejauh "+jarak+" km");
        }else{
            System.out.println("Pesawat tempur menjelajah sejauh "+jarak+" km.");
            setLevelEnergi(getLevelEnergi() - dikonsumsi);
        }
    }

    @Override
    public void isiEnergi(int jumlah) {
        int newEnergi = getLevelEnergi() + jumlah;
        if (newEnergi <= 100) {
            setLevelEnergi(newEnergi);
            System.out.println("Pesawat Tempur mengisi energi sebanyak "+jumlah+" | Energi saat ini: "+getLevelEnergi());
        }else if (newEnergi > 100){
            int sisa = Math.abs(100-newEnergi);
            System.out.println("Energi sudah full, sisa energi tak terpakai: "+sisa);
        }
    }

    void tembakRudal(int Rudal){
        if(jumlahRudal > 0 ){
            jumlahRudal -= Rudal;
        System.out.println ("Menembakkan "+Rudal+" rudal!");
        }else{
             System.out.println("Gagal menembak, rudal kurang");
        }
    }
}
