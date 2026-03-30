public class Manusia {
    private String nama;
    private boolean jenisKelamin;
    private String nik;
    private boolean menikah;

    public Manusia(String nama, String nik, boolean jenisKelamin, boolean menikah){
        this.nama = nama;
        this.jenisKelamin = jenisKelamin;
        this.nik = nik;
        this.menikah = menikah;
    }

    public String getNama() {
        return nama;
    }

    public String getNik() {
        return nik;
    }

    public String getJenisKelamin(){
        return jenisKelamin ? "Laki-laki" : "Perempuan";
    }

    public double getTunjangan(){
        if (jenisKelamin == true && menikah == true){
            return 25; 
        } else if (jenisKelamin == false && menikah == true){
            return 20;
        } else {
            return 15;
        }
    }

    public double getPendapatan(){
       return getTunjangan();
    }

    public void setNama(String nama) {
        this.nama = nama;
    }

    public void setNik(String nik) {
        this.nik = nik;
    }

    public void setJenisKelamin(boolean jenisKelamin) {
        this.jenisKelamin = jenisKelamin;
    }

    public void setMenikah(boolean menikah) {
        this.menikah = menikah;
    }

    @Override
    public String toString() {
        return "nama : " + nama +
               "\nnik : " + nik +
               "\njenisKelamin : " + getJenisKelamin() +
               "\npendapatan : " + getPendapatan();
    }

}

