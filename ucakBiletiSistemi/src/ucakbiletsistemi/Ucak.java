package ucakbiletsistemi;

public class Ucak {

    private final String havayolu;
    private final int koltukKapasitesi;

    public Ucak(String havayolu, int koltukKapasitesi) {
        this.havayolu = havayolu;
        this.koltukKapasitesi = koltukKapasitesi;
    }

    public String getHavayolu() {
        return havayolu;
    }

    public int getKoltukKapasitesi() {
        return koltukKapasitesi;
    }

    public void ucakBilgileriniGoster() {
        System.out.println("Havayolu: " + havayolu);
        System.out.println("Koltuk Kapasitesi: " + koltukKapasitesi);
    }
}