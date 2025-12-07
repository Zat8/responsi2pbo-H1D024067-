class mesinMotor extends defaultMesin {
    // Variabel khusus mesin motor (tipeMotor)
    public String tipeMotor;

    // Constructor
    mesinMotor(String namaMesin, int tenagaHp, String tipeMotor) {
        super(namaMesin, tenagaHp);
        this.tipeMotor = tipeMotor;
    }

    @Override
    void tampilInfo() {
        // Override info mesin motor
        System.out.println("Mesin: " +namaMesin+ " | Tipe: " +tipeMotor+ " | Tenaga: " +tenagaHp+ "HP");
    }

    @Override
    double nilaiPerforma() {
        // Override performa mesin motor
        return tenagaHp * 1.2;
    }

    @Override
    String kategoriMesin() {
        // Override kategori
        return "Mesin Motor";
    }

    void suaraMesin() {
        // Suara mesin motor
        System.out.println("Brummm! Mesin motor menyala!");
    }
}
