class UjiKaryawan {
    public static void main(String[] args) {
        // Tampilkan HeaderSide panel
        System.out.println("=== DATA KARYAWAN TECHMAJU ===");
        Karyawan k1 = new Karyawan("Budi Santoso", 4000000);
        // Tampilkan info Karyawan biasa
        System.out.println("Status: Karyawan Biasa");
        k1.tampilInfo();
        
        System.out.println(); // Baris baru/jarak
        // Buat objek Manajer (Siti)
        Manajer m1 = new Manajer("Siti Aminah", 6000000,2500000);
        // Tampilkan info Manajer
        System.out.println("Status: Manajer");
        m1.tampilInfo();
        
    }
}