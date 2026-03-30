public class Test {
    public static void main(String[] args) {

        System.out.println("=============================");
        Manusia Norman = new Manusia("Norman", "1111", true, true);
        System.out.println(Norman);
        System.out.println("=============================");
        Manusia Tiara = new Manusia("Tiara", "2222", false, true);
        System.out.println(Tiara);
        System.out.println("=============================");
        //laki-laki belum menikah
        Manusia Johan = new Manusia("Johan", "3333", true, false);
        System.out.println(Johan);
        System.out.println("=============================");
        //perempuan belum menikah
        Manusia Fuji = new Manusia("Fuji", "4444", false, false);
        System.out.println(Fuji);
        System.out.println("=============================");

        MahasiswaFILKOM Ilham1 = new MahasiswaFILKOM("255150701111004", 2.99, "Ilham", "1405", true, false);
        System.out.println(Ilham1);
        System.out.println("=============================");
        MahasiswaFILKOM Ilham2 = new MahasiswaFILKOM("255150701111004", 3.45, "Ilham", "1405", true, false);
        System.out.println(Ilham2);
        System.out.println("=============================");
        MahasiswaFILKOM Ilham3 = new MahasiswaFILKOM("255150701111004", 3.99, "Ilham", "1405", true, false);
        System.out.println(Ilham3);
        System.out.println("=============================");

        Pekerja Chris = new Pekerja(750, 2023, 3, 2, 2, "Chris", "8888", true, true);
        System.out.println(Chris);
        System.out.println("=============================");
        Pekerja KimDahyun = new Pekerja(65000, 2017, 3, 2, 0, "Kim Dahyun", "9999", false, true);
        System.out.println(KimDahyun);
        System.out.println("=============================");
        Pekerja Furab = new Pekerja(1000, 2005, 3, 2, 10, "Furab", "4455", true, true);
        System.out.println(Furab);
        System.out.println("=============================");

        Manager ParkJinyoung = new Manager("Producer", 7500, 2010, 3, 2, 2, "Park Jin-young(JYP)", "9876", true, true);
        System.out.println(ParkJinyoung);
        System.out.println("=============================");

    }
}
