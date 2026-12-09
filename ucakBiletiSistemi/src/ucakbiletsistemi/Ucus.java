package ucakbiletsistemi;

public class Ucus {

    private final String ucusNo;
    private final String kalkisYeri;
    private final String varisYeri;
    private final String tarih;
    private final String saat;
    private final double fiyat;

    public Ucus(String ucusNo, String kalkisYeri, String varisYeri,
                String tarih, String saat, double fiyat) {

        this.ucusNo = ucusNo;
        this.kalkisYeri = kalkisYeri;
        this.varisYeri = varisYeri;
        this.tarih = tarih;
        this.saat = saat;
        this.fiyat = fiyat;
    }

    public String getUcusNo() {
        return ucusNo;
    }

    public String getKalkisYeri() {
        return kalkisYeri;
    }

    public String getVarisYeri() {
        return varisYeri;
    }

    public double getFiyat() {
        return fiyat;
    }

    public void ucusBilgileriniGoster() {

        System.out.println("Ucus No: " + ucusNo);
        System.out.println("Kalkis Yeri: " + kalkisYeri);
        System.out.println("Varis Yeri: " + varisYeri);
        System.out.println("Tarih: " + tarih);
        System.out.println("Saat: " + saat);
        System.out.println("Bilet Fiyati: " + fiyat + " TL");
    }
}