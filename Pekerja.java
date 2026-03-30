import java.time.LocalDate;
import java.time.Period;

public class Pekerja extends Manusia {
    private double gaji;
    private LocalDate tahunMasuk;
    private int jumlahAnak;

    public Pekerja(double gaji, int tahun, int bulan, int hari, int jumlahAnak,
                   String nama, String nik, boolean jenisKelamin, boolean menikah) {
        super(nama, nik, jenisKelamin, menikah);
        this.gaji = gaji;
        this.tahunMasuk = LocalDate.of(tahun, bulan, hari);
        this.jumlahAnak = jumlahAnak;
    }

    public double getGaji(){
        return gaji;
    }

    public LocalDate getTahunMasuk(){
        return tahunMasuk;
    }

    public int getJumlahAnak(){
        return jumlahAnak;
    }

    public double getBonus(){
        int periodeKerja = Period.between(tahunMasuk, LocalDate.now()).getYears();

        if (periodeKerja <= 5){
            return 0.05 * gaji;
        } else if (periodeKerja <= 10){
            return 0.1 * gaji;
        } else {
            return 0.15 * gaji;
        }
    }

    public double getTunjanganAnak(){
       return jumlahAnak * 20;
    }

    public double getGajiTotal(){
        return gaji + getBonus() + getTunjanganAnak();
    }

    public void setGaji(double gaji){
        this.gaji = gaji;
    }

    public void setTahunMasuk(LocalDate tahunMasuk){
        this.tahunMasuk = tahunMasuk;
    }

    public void setJumlahAnak(int jumlahAnak){
        this.jumlahAnak = jumlahAnak;
    }

    @Override
    public double getPendapatan() {
        return super.getPendapatan() + getGajiTotal();
    }

    @Override
    public String toString() {
        return super.toString() +
               "\ntahun masuk : " + tahunMasuk.getDayOfMonth() + " " +
               tahunMasuk.getMonthValue() + " " + tahunMasuk.getYear() +
               "\njumlah anak : " + jumlahAnak +
               "\ngaji : " + gaji;
    }
}
