class Pengguna {
    private int umur;
    private double beratBadan;
    private double tinggiBadan;
    final private double faktorAktivitas = 1.2;

    public Pengguna(int umur, double beratBadan, double tinggiBadan) {
        this.umur = umur;
        this.beratBadan = beratBadan;
        this.tinggiBadan = tinggiBadan;
    }

    double hitungBMI() {
        double tinggiMeter = tinggiBadan / 100;
        double BMI = beratBadan / (tinggiMeter * tinggiMeter);
        return BMI;
    }

    void tampilKategori() {
        double BMI = hitungBMI();
        if(BMI < 18.5) System.out.println("Kategori: Kurus");
        else if(BMI < 25) System.out.println("Kategori: Normal");
        else if(BMI >= 25) System.out.println("Kategori: Obesitas");
    }

    double hitungKalori() {
        return beratBadan * faktorAktivitas * 10;
    }

    void tampilInfo() {
        System.out.println("=== Informasi Kesehatan Pengguna ===");
        System.out.println("Umur: " +umur+ " Tahun");
        System.out.println("Berat: " +beratBadan+ " Kg");
        System.out.println("Tinggi: " +tinggiBadan+ " cm");
        System.out.println("BMI: " +hitungBMI());
        tampilKategori();
        System.out.println("Kebutuhan Kategori: " +hitungKalori()+ " Kal/hari");
        System.out.println("====================================");
    }
}