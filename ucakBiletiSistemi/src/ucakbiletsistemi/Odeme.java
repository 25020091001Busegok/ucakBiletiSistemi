package ucakbiletsistemi;

public class Odeme {

    private final int odemeNo;
    private final double tutar;
    private final String odemeYontemi;
    private boolean odemeDurumu;

    private static int sayac = 1;

    public Odeme(double tutar, String odemeYontemi) {

        this.odemeNo = sayac++;
        this.tutar = tutar;
        this.odemeYontemi = odemeYontemi;
        this.odemeDurumu = false;
    }

    public void odemeYap() {

        odemeDurumu = true;

        System.out.println("Odeme basariyla gerceklestirildi.");
    }

    public void odemeBilgileriniGoster() {

        System.out.println("\n----- ODEME BILGILERI -----");

        System.out.println("Odeme No: " + odemeNo);
        System.out.println("Tutar: " + tutar + " TL");
        System.out.println("Odeme Yontemi: " + odemeYontemi);

        System.out.println("Odeme Durumu: "
                + (odemeDurumu ? "Odendi" : "Odenmedi"));
    }

    public boolean isOdemeDurumu() {
        return odemeDurumu;
    }

    public double getTutar() {
        return tutar;
    }
}