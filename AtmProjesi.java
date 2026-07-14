import java.util.Scanner;

public class AtmProjesi {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int bakiye = 1000;
        String islemler = "1.İşlem: Bakiye Öğrenme\n" + "2.İşlem: Para Çekme\n" + "3.İşlem Para Yatırma\n"
                + "Çıkış için q'a basınız";
        System.out.println("*************************************");
        System.out.println(islemler);
        System.out.println("*************************************");
        while (true) {
            System.out.println("Lütfen islem seciniz: ");
            String islem = scanner.nextLine();
            if (islem.equals("q")) {
                System.out.println("Programdan Çıkılıyor... ");
                break;
            } else if (islem.equals("1")) {
                System.out.println("Bakiyeniz : " + bakiye + " TL");

            } else if (islem.equals("2")) {

                while (true) {
                    System.out.println("Lütfen çekmek istediğiniz para miktarını giriniz");
                    int miktar = scanner.nextInt();
                    scanner.nextLine();
                    if (miktar <= 0) {
                        System.out.println("Geçersiz miktar! Lütfen 0'dan büyük bir sayı giriniz");
                    } else if (miktar > bakiye) {
                        System.out.println("Yetersiz bakiye! Lütfen geçerli bir miktar giriniz");
                    } else {
                        bakiye -= miktar;
                        System.out.println("Para çekme işleminiz başarılı");
                        System.out.println("Kalan bakiyeniz: " + bakiye);
                        break;

                    }

                }

            } else if (islem.equals("3")) {

                while (true) {
                    System.out.println("Lütfen yatırmak istediğiniz para miktarını giriniz");
                    int yatırılacakPara = scanner.nextInt();
                    scanner.nextLine();
                    if (yatırılacakPara <= 0) {
                        System.out.println("Lütfen geçerli bir miktar seçiniz");

                    } else {
                        bakiye += yatırılacakPara;
                        System.out.println("Para yatırma işlemi bitti");
                        System.out.println("Şuanki bakiyeniz: " + bakiye);
                        break;
                    }

                }

            }

        }
        scanner.close();

    }

}
