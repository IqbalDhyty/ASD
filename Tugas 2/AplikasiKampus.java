public class AplikasiKampus {
    public static void main(String[] args) {
        
        SLL daftarMahasiswa = new SLL();

        
        Mahasiswa m1 = new Mahasiswa("24001", "Budi", 3.85);
        Mahasiswa m2 = new Mahasiswa("24002", "Sari", 3.92);
        Mahasiswa m3 = new Mahasiswa("24003", "Rian", 3.75);
        Mahasiswa m4 = new Mahasiswa("24004", "Dina", 3.99);

        
        System.out.println("Menambahkan data mahasiswa...");
        daftarMahasiswa.addFirst(new Node(m1));
        daftarMahasiswa.addLast(new Node(m2));
        daftarMahasiswa.addLast(new Node(m3));

       
        daftarMahasiswa.print();

        System.out.println("\nMenambahkan Dina di awal list...");
        daftarMahasiswa.addFirst(new Node(m4));

       
        daftarMahasiswa.print();

        System.out.println("\n--- Mengakses data ---");
      
        int index = 2;
        Mahasiswa mhs = (Mahasiswa) daftarMahasiswa.getData(index); 
        if (mhs != null) {
            System.out.println("Data mahasiswa di indeks " + index + ":");
            System.out.println("Nama: " + mhs.getNama());
            System.out.println("IPK: " + mhs.getIpk());
        }
    }
}