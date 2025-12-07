class Customer {
    // TODO: Buatkan atribut
    public String namaLengkap;
    public String nomorIdentitasCustomer;
    public int totalBelanja;

    // TODO: Sediakan constructor
    public Customer(String namaLengkap, String nomorIdentitasCustomer, int totalBelanja) {
        this.namaLengkap = namaLengkap;
        this.nomorIdentitasCustomer = nomorIdentitasCustomer;
        this.totalBelanja = totalBelanja;
    }

    void tampilkanInfo() {
        // TODO: tampilkan data customer
        System.out.println("Nama: " +namaLengkap+ "| ID: " +nomorIdentitasCustomer+ "| Total Belanja: Rp" +totalBelanja);
    }
}
