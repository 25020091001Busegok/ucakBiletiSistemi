package ucakbiletsistemi;

public class Yolcu {

    private final String ad;
    private final String soyad;

  

    public Yolcu(String ad, String soyad, String tc, String telefon) {
        this.ad = ad;
        this.soyad = soyad;
     
    
    }

    public String getAd() {
        return ad;
    }

    public String getSoyad() {
        return soyad;
    }

   

 

    public void yolcuBilgileriniGoster() {
        System.out.println("Ad: " + ad);
        System.out.println("Soyad: " + soyad);
        
    
    }
}