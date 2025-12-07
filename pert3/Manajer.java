class Manajer extends Karyawan {
    public double tunjangan;
    // Constructor
    public Manajer(String nama, double gajiPokok, double tunjangan) {
        super(nama, gajiPokok);
        this.tunjangan = tunjangan;
    }

    @Override
    void tampilInfo() {
        System.out.println("Nama: " +nama+ "| Gaji Pokok: Rp " +gajiPokok+ "| Tunjangan: Rp" +tunjangan);
        System.out.println("Total: Rp " +(gajiPokok+tunjangan));
    }
}