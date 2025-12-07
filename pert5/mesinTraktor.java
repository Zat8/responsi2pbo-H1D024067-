class mesinTraktor extends defaultMesin {
    // Variabel khusus mesin traktor (kapasitasTarik)
    public double kapasitasTarik;

    // Constructor
    mesinTraktor(String namaMesin, int tenagaHp, double kapasitasTarik) {
        super(namaMesin, tenagaHp);
        this.kapasitasTarik = kapasitasTarik;
    }

    @Override
    void tampilInfo() {
        // Override info mesin traktor
        System.out.println("Mesin: " +namaMesin+ " | Tarik: " +kapasitasTarik+ " ton | Tenaga: " +tenagaHp+ "HP");
    }

    @Override
    double nilaiPerforma() {
        // Override performa traktor
        return (tenagaHp * 0.9) + (kapasitasTarik * 10);
    }

    @Override
    String kategoriMesin() {
        // Override kategori traktor
        return "Mesin Traktor";
    }

    void suaraMesin() {
        // Suara traktor
        System.out.println("GGGRRRR! Hidup mesinnn!");
    }
}
