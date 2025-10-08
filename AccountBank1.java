
package com.mycompany.tugaskapsul;

import java.util.ArrayList; //mengimpor kelas ArrayList dari java.util untuk digunakan sebagai struktur data untuk mneyimpan riwayat transaksi

public class AccountBank1 {  //deklarasi kelas bank akun
    private String accountNumber; //menyimpan nomor rekening dengan akses yang dibatasi (private)
    private String ownerName; //menyimpan nama pemilik akun
    private double balance; //menyimpan saldo akun (tipe data double mendukung angka desimal dan dapat menyimpan nilai yang sangat besar atau kecil)
    private final ArrayList<String> transactionHistory; //mode private final disini mengidentifikasi bahwa isi list tidak bisa diganti setelah inisialisasi, tapi isi list bisa ditambah atau diubah
                                                        //menyimpan daftar riwayat transaksi 
    public AccountBank1 (String accountNumber, String ownerName, double initialBalance){ //kontruksi publik dengan parameter; untuk menginisialisasi objek dan validasi input
        if (accountNumber == null || accountNumber.trim().isEmpty()) { //logika if digunakan untuk mengecek kondisi tertentu (misalnya apakah accountnumber null atau kosong)
            throw new IllegalArgumentException("Nomor akun tidak boleh kosong.");  //dan memastikan data yang diterima (nomor akun, nama dan saldo) memenuhi syarat
        }
        if (ownerName == null || ownerName.trim().isEmpty()) {
            throw new IllegalArgumentException("Nama pemilik tidak boleh kosong.");
        }
        if (initialBalance < 0) {
            throw new IllegalArgumentException("Saldo awal tidak boleh negatif.");
        }
        //menginisialisasi atribut
        this.accountNumber = accountNumber; //
        this.ownerName = ownerName;
        this.balance = initialBalance;
        this.transactionHistory = new ArrayList<>(); //membuat arraylist baru untuk riwayat
        //mencetak pembuatan akun
        System.out.println(" Akun " + ownerName + " dengan nomor " + accountNumber + " berhasil dibuat. " + " Saldo awal: " + formatRupiah(initialBalance));
        addToHistory("Akun dibuat dengan saldo awal: " + formatRupiah(initialBalance));
    }
    // Constructor overload tanpa initialBalance (default 0)
    public AccountBank1(String accountNumber, String ownerName) { 
        this(accountNumber, ownerName, 0.0);
    }
    // Getter untuk accountNumber (read-only)
    public String getAccountNumber() { // ini merupakan metode publik yang mengembalikan nilai accountNumber; memungkinkan akses read-only ke nomor akun tanpa mengubahnya
        return accountNumber;
    }
    // Getter untuk ownerName
    public String getOwnerName() { //mengembalikan nilai ownerName; dan memberikan akses read-only ke nama pemilik
        return ownerName;
    }
    // Setter untuk ownerName dengan validasi
    public void setOwnerName(String ownerName) { 
        if (ownerName == null || ownerName.trim().isEmpty()) {
            System.out.println("Error: Nama pemilik tidak boleh kosong. Perubahan dibatalkan."); //memeriksa jika nama null atau kosong setelah menghapus spasi. Jika invalid, sistem akan mencetak pesan error dan menhentikan proses
            return;
        }
        this.ownerName = ownerName.trim();
        addToHistory("Nama pemilik diubah menjadi: " + ownerName); //mencatat perubahan ke riwayat transaksi
        System.out.println("Nama pemilik berhasil diubah menjadi: " + ownerName);
    }
    // Getter untuk balance (read-only)
    public double getBalance() { //metode untuk menambah saldo
        return balance;
    }
    // Method deposit dengan validasi
    public void deposit(double amount) {
        if (amount <= 0) {
            System.out.println("Error: Jumlah setoran harus lebih besar dari 0."); //ini untuk memeriksa jika jumlah penyetoran nol atau negatif. Jika iya, sistem akan mencetak pesan error dan menghentikan proses            addToHistory("Upaya setoran gagal: Jumlah tidak valid (Rp" + formatRupiah(amount) + ")");
            return;
        }
        balance += amount; //menambahkan jumlah ke saldo akun
        String desc = "Setoran berhasil: " + formatRupiah(amount) + ". Saldo sekarang: " + formatRupiah(balance); //membuat deskripsi transaksi dengan format mata uang
        System.out.println(desc);
        addToHistory(desc); //menyimpan deskripsi ke riwayat transaksi
    }
    // Method withdraw dengan validasi
    public void withdraw(String string, double amount) { //metode withdraw digunakan untuk menarik sejumlah uang dari saldo akun
        if (amount <= 0) { //validasi amount negatif; amount adalah parameter yang mewakili jumlah uang yang ingin ditarik atau ditransfer.
            System.out.println("Error: Jumlah penarikan harus lebih besar dari 0.");                                                                                                                                                                                
            addToHistory("Upaya penarikan gagal: Jumlah tidak valid (Rp" + formatRupiah(amount) + ")");
            return;
        }
        if (amount > balance) { //jika amount lebih besar dibanding balance (variabel yang mewakili jumlah saldo yg tersedia di akun bank), maka akan terjadi error
            System.out.println("Error: Saldo tidak mencukupi untuk penarikan Rp" + formatRupiah(amount) + ". Saldo saat ini: " + formatRupiah(balance));
            addToHistory("Upaya penarikan gagal: Saldo tidak mencukupi (Rp" + formatRupiah(amount) + ")");
            return;
        }
        balance -= amount; //eksekusi penarikan apabila valid
        String desc = "Penarikan berhasil: " + formatRupiah(amount) + ". Saldo sekarang: " + formatRupiah(balance);
        System.out.println(desc);
        addToHistory(desc);
    }
    // Method transfer ke akun lain dengan validasi
    public void transfer(String string, AccountBank1 target, double amount) {
        if (target == null) { //validasi target null
            System.out.println("Error: Akun tujuan tidak valid.");
            addToHistory("Upaya transfer gagal: Akun tujuan tidak valid");
            return;
        }
        if (amount <= 0) { //validasi apabila amount kurang atau sama dengan 0 maka akan error
            System.out.println("Error: Jumlah transfer harus lebih besar dari 0.");
            addToHistory("Upaya transfer gagal: Jumlah tidak valid (Rp" + formatRupiah(amount) + ")");
            return;
        }
        if (amount > balance) { //validasi apabila amount lebih besar dari balance maka akan terjadi error
            System.out.println("Error: Saldo tidak mencukupi untuk transfer Rp" + formatRupiah(amount) + ". Saldo saat ini: " + formatRupiah(balance));
            addToHistory("Upaya transfer gagal: Saldo tidak mencukupi (Rp" + formatRupiah(amount) + ")");
            return;
        }
        this.balance -= amount; //jika eksekusi valid kurangi saldo akun
        target.balance += amount; //jika eksekusi valid saldo akun target bertambah
        // Lakukan transfer: withdraw dari sumber, deposit ke target
       
         String desc = "Transfer berhasil: Rp" + formatRupiah(amount) + " dari " + ownerName + " (Akun " + accountNumber + ") ke " + target.getOwnerName() + " (Akun " + target.getAccountNumber() + ").";
        System.out.println(desc);
        addToHistory(desc);
        // Tambah riwayat ke target juga
        target.addToHistory("Menerima transfer: " + desc);
    }
    // Method untuk tampilkan saldo dengan format
    public void printBalance() {
        System.out.println("Saldo " + ownerName + " (Akun " + accountNumber + ") sekarang: " + formatRupiah(balance));
    }
     // Opsional: Method untuk tampilkan riwayat transaksi
    public void printTransactionHistory() {
        System.out.println("\nRiwayat Transaksi untuk " + ownerName + " (Akun " + accountNumber + "):");
        if (transactionHistory.isEmpty()) { //memeriksa apakah daftar riwayat kosong, jika ya, cetak"Tidak ada transaksi"
            System.out.println("Tidak ada transaksi.");
        } else {
            for (String tx : transactionHistory) { //jika tidak kosong, loop for-each(for (string tx; transactionHistory) 
                System.out.println(" - " + tx);    //mengambil setiap entri tx dari TransactionHistory dan cetak dengan awalan "-"
            }
        }
        System.out.println();
    }
    // Helper method: Tambah ke riwayat (private)
    private void addToHistory(String description) { //dengan menjadikan addHistory sebagai private, metode ini hanya dapat dipanggil di dalam kelas itu sendiri
        transactionHistory.add(description);        //(misalnya oleh transfer atau withdraw), sehingga data transactionHistory tetap terkontrol dan tidak dapat diubah sembarangan
    }
     // Helper method: Format Rupiah dengan titik pemisah ribuan
    private String formatRupiah(double amount) {
        // Sederhana: Gunakan String.format untuk ribuan
        java.text.DecimalFormat df = new java.text.DecimalFormat("#,###.##");
        return df.format(amount).replace(",", ".");
    }
}

