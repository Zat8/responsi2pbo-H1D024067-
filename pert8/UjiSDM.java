public class UjiSDM {
    public static void main(String[] args) {

        ProgrammerMagang m1 = new ProgrammerMagang("Andi", 50000, "1234");

        System.out.println("\n=== Pengujian Programmer Magang ===");
        int totalJamKerja = 160;
        double gaji = m1.hitungGaji(totalJamKerja);
        System.out.println("Gaji "+m1.getNama()+" ("+totalJamKerja+" jam) adalah: "+gaji );

        System.out.println("Status Cuti: " + m1.getStatusCuti());
        m1.login("4321");
        m1.login("1234");
        System.out.println("Role Akses: " + m1.getRoleAkses());
        m1.perpanjangKontrak(6);
        m1.logout();
    }
}
