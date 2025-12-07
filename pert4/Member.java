class Member extends Customer {
    // TODO: Tambahkan atribut tambahan
    public int poinReward;
    public String levelKeanggotaan;

    // TODO: Buat constructor dengan super
    public Member (String namaLengkap, String nomorIdentitasCustomer, int totalBelanja, int poinReward, String levelKeanggotaan) {
        super(namaLengkap, nomorIdentitasCustomer, totalBelanja);
        this.poinReward = poinReward;
        this.levelKeanggotaan = levelKeanggotaan;
    }

    @Override
    void tampilkanInfo() {
        // TODO: panggil super, lalu tampilkan data tambahan
        System.out.println("Nama: " +namaLengkap+ "| ID: " +nomorIdentitasCustomer+ "| Total Belanja: Rp" +totalBelanja);
        System.out.println("Poin reward: " +poinReward+ "| level keanggotaan: " +levelKeanggotaan);
    }
}
