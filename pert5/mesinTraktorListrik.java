class mesinTraktorListrik extends mesinTraktor {
    // Variabel khusus mesin traktor listrik (kapasitasBaterai)
    public double kapasitasBaterai;

    // Constructor
    mesinTraktorListrik(String namaMesin, int tenagaHp, double kapasitasTarik, double kapasitasBaterai) {
        super(namaMesin, tenagaHp, kapasitasTarik);
        this.kapasitasBaterai = kapasitasBaterai;
    }

    @Override
    void tampilInfo() {
        // Override info traktor listrik
        System.out.println("Mesin: " +namaMesin+ " | Tarik: " +kapasitasTarik+ " ton | Baterai: "+kapasitasBaterai+
                " kWh | Tenaga: " +tenagaHp+ "HP");
    }

    @Override
    double nilaiPerforma() {
        // Override performa traktor listrik
        return (tenagaHp * 1.1) + (kapasitasBaterai * 5);
    }

    @Override
    String kategoriMesin() {
        // Override kategori listrik
        return "Mesin Traktor Listrik";
    }

    @Override
    void suaraMesin() {
        // Suara traktor listrik
        System.out.println("Bzzzzz! Mesin traktor listrik aktif!");
    }
}
