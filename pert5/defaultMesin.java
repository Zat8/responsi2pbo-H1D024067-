class defaultMesin {
    // Variabel umum mesin (namaMesin, tenagaHP)
    public String namaMesin;
    public int tenagaHp;

    // Constructor
    public defaultMesin(String namaMesin, int tenagaHp) {
        this.namaMesin = namaMesin;
        this.tenagaHp = tenagaHp;
    }

    public String getNamaMesin(){
        return namaMesin;
    }

    void tampilInfo() {
        // Tampilkan info dasar mesin
        System.out.println("Mesin: " +namaMesin+ "| Tenaga: " +tenagaHp+ "HP");
    }

    double nilaiPerforma() {
        // Hitung performa dasar
        return tenagaHp * 0.1;
    }

    String kategoriMesin() {
        // Kategori default
        return "Mesin Umum";
    }

    void suaraMesin() {}
}