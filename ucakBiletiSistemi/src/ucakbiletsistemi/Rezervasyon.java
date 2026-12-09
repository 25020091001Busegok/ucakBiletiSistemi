package ucakbiletsistemi;

public class Rezervasyon {

    private final int rezervasyonNo;
    private final Yolcu yolcu;
    private final Ucus ucus;
    private final String koltukNo;
    private boolean aktif;

    private static int sayac = 5000;

    public Rezervasyon(Yolcu yolcu, Ucus ucus, String koltukNo) {

        this.rezervasyonNo = sayac++;
        this.yolcu = yolcu;
        this.ucus = ucus;
        this.koltukNo = koltukNo;
        this.aktif = true;
    }

    public void rezervasyonBilgileriniGoster() {

        System.out.println("\n----- REZERVASYON BILGILERI -----");

        System.out.println("Rezervasyon No: " + rezervasyonNo);
        System.out.println("Koltuk No: " + koltukNo);

        yolcu.yolcuBilgileriniGoster();

        ucus.ucusBilgileriniGoster();

        System.out.println("Rezervasyon Durumu: "
                + (aktif ? "Aktif" : "Iptal Edildi"));
    }

    public void rezervasyonIptalEt() {
        aktif = false;
        System.out.println("Rezervasyon iptal edildi.");
    }

    public boolean isAktif() {
        return aktif;
    }
}
