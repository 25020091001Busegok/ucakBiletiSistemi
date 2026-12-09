package ucakbiletsistemi;

public class Bilet {

    private final int biletNo;
    private final Yolcu yolcu;
    private final Ucus ucus;
    private boolean satinAlindi;

    private static int sayac = 1000;

    public Bilet(Yolcu yolcu, Ucus ucus) {

        this.biletNo = sayac++;
        this.yolcu = yolcu;
        this.ucus = ucus;
        this.satinAlindi = false;
    }

    public void satinAl() {
        satinAlindi = true;
        System.out.println("Bilet satin alma islemi tamamlandi.");
    }

    public void biletBilgileriniGoster() {

        System.out.println("\n----- BILET BILGILERI -----");

        System.out.println("Bilet No: " + biletNo);

        yolcu.yolcuBilgileriniGoster();

        ucus.ucusBilgileriniGoster();

        System.out.println("Bilet Durumu: "
                + (satinAlindi ? "Satın Alindi" : "Satin Alinmadi"));
    }

    public double getFiyat() {
        return ucus.getFiyat();
    }

    public boolean isSatinAlindi() {
        return satinAlindi;
    }
}