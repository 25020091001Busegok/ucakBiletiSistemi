package ucakbiletsistemi;

import javax.swing.*;
import java.awt.*;

public class UcakBiletSistemi extends JFrame {

    Ucak ucak;
    Ucus ucus;
    Yolcu yolcu;
    Bilet bilet;
    Rezervasyon rezervasyon;
    Odeme odeme;

    JComboBox<String> ucusSec;
    JComboBox<String> odemeSec;

    JLabel secilenKoltuk;

    String koltuk = "";

    boolean rezervasyonYapildi = false;
    boolean biletAlindi = false;
    boolean odemeYapildi = false;

    Ucus[] ucuslar = {
        new Ucus("AJ101", "Istanbul", "Ankara",
                "15.12.2026", "09:30", 1500),

        new Ucus("AJ102", "Istanbul", "Izmir",
                "16.12.2026", "14:30", 1800),

        new Ucus("AJ103", "Ankara", "Antalya",
                "17.12.2026", "19:00", 2000)
    };

    String[] ucusBilgileri = {
        "Istanbul - Ankara / 1500 TL",
        "Istanbul - Izmir / 1800 TL",
        "Ankara - Antalya / 2000 TL"
    };

    public UcakBiletSistemi() {

        ucak = new Ucak("AnadoluJet", 180);

        yolcu = new Yolcu(
                "Buse", "Gok",
                "12345678901", "05550000000"
        );

        setTitle("AnadoluJet Bilet Sistemi");
        setSize(750, 650);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        Color arkaPlan = new Color(255, 228, 235);
        Color pembe = new Color(230, 140, 170);

        JPanel anaPanel = new JPanel();
        anaPanel.setBackground(arkaPlan);
        anaPanel.setLayout(null);

        JLabel baslik = new JLabel(
                "ANADOLUJET BILET SISTEMI",
                JLabel.CENTER
        );

        baslik.setFont(new Font("Arial", Font.BOLD, 25));
        baslik.setBounds(100, 20, 550, 40);

        anaPanel.add(baslik);

        JLabel yolcuBilgi = new JLabel(
                "Yolcu: BUSE GOK"
        );

        yolcuBilgi.setBounds(70, 85, 250, 30);
        yolcuBilgi.setFont(new Font("Arial", Font.BOLD, 16));

        anaPanel.add(yolcuBilgi);

        JLabel ucusBaslik = new JLabel("Ucus Seciniz:");

        ucusBaslik.setBounds(70, 135, 150, 30);

        anaPanel.add(ucusBaslik);

        ucusSec = new JComboBox<>(ucusBilgileri);

        ucusSec.setBounds(200, 135, 350, 30);

        anaPanel.add(ucusSec);

        JLabel koltukBaslik = new JLabel(
                "Koltuk Secimi:"
        );

        koltukBaslik.setBounds(70, 190, 150, 30);

        anaPanel.add(koltukBaslik);

        JPanel koltukPanel = new JPanel();

        koltukPanel.setBounds(200, 185, 350, 130);
        koltukPanel.setBackground(arkaPlan);
        koltukPanel.setLayout(new GridLayout(3, 4, 10, 10));

        for (int i = 1; i <= 12; i++) {

            JButton koltukButon = new JButton(
                    String.valueOf(i)
            );

            koltukButon.setBackground(Color.WHITE);

            String koltukNo = String.valueOf(i);

            koltukButon.addActionListener(e -> {

                if (!rezervasyonYapildi) {

                    koltuk = koltukNo;

                    secilenKoltuk.setText(
                            "Secilen Koltuk: " + koltuk
                    );

                    koltukButon.setBackground(pembe);

                }

            });

            koltukPanel.add(koltukButon);
        }

        anaPanel.add(koltukPanel);

        secilenKoltuk = new JLabel(
                "Secilen Koltuk: Yok"
        );

        secilenKoltuk.setBounds(200, 325, 250, 30);

        anaPanel.add(secilenKoltuk);

        JButton rezervasyonButon = new JButton(
                "Rezervasyon Yap"
        );

        rezervasyonButon.setBounds(70, 390, 170, 40);
        rezervasyonButon.setBackground(pembe);

        anaPanel.add(rezervasyonButon);

        JButton biletButon = new JButton(
                "Bilet Satin Al"
        );

        biletButon.setBounds(270, 390, 170, 40);
        biletButon.setBackground(pembe);

        anaPanel.add(biletButon);

        JButton odemeButon = new JButton(
                "Odeme Yap"
        );

        odemeButon.setBounds(470, 390, 170, 40);
        odemeButon.setBackground(pembe);

        anaPanel.add(odemeButon);

        JLabel odemeBaslik = new JLabel(
                "Odeme Yontemi:"
        );

        odemeBaslik.setBounds(70, 460, 150, 30);

        anaPanel.add(odemeBaslik);

        String[] yontemler = {
            "Kredi Karti",
            "Banka Karti"
        };

        odemeSec = new JComboBox<>(yontemler);

        odemeSec.setBounds(200, 460, 250, 30);

        anaPanel.add(odemeSec);

        // Rezervasyon islemi

        rezervasyonButon.addActionListener(e -> {

            if (koltuk.equals("")) {

                JOptionPane.showMessageDialog(
                        this, "Lutfen koltuk seciniz."
                );

            } else {

                int secim = ucusSec.getSelectedIndex();

                ucus = ucuslar[secim];

                rezervasyon = new Rezervasyon(
                        yolcu, ucus, koltuk
                );

                rezervasyonYapildi = true;

                JOptionPane.showMessageDialog(
                        this,
                        "Rezervasyon Tamamlandi!\nKoltuk: " + koltuk
                );

            }

        });

        // Bilet satin alma

        biletButon.addActionListener(e -> {

            if (!rezervasyonYapildi) {

                JOptionPane.showMessageDialog(
                        this,
                        "Once rezervasyon yapmalisiniz."
                );

            } else if (!biletAlindi) {

                bilet = new Bilet(yolcu, ucus);

                biletAlindi = true;

                JOptionPane.showMessageDialog(
                        this,
                        """
                        Biletiniz olusturuldu!
                        Bilet No: 1000
                        Koltuk: """ + koltuk
                );

            } else {

                JOptionPane.showMessageDialog(
                        this,
                        "Bilet zaten olusturuldu."
                );

            }

        });

        // Odeme islemi

        odemeButon.addActionListener(e -> {

            if (!biletAlindi) {

                JOptionPane.showMessageDialog(
                        this,
                        "Once bilet satin almalisiniz."
                );

            } else if (!odemeYapildi) {

                int secim = ucusSec.getSelectedIndex();

                double fiyat = ucuslar[secim].getFiyat();

                String yontem = (String)
                        odemeSec.getSelectedItem();

                odeme = new Odeme(fiyat, yontem);

                odeme.odemeYap();

                bilet.satinAl();

                odemeYapildi = true;

                JOptionPane.showMessageDialog(
                        this,
                        """
                        ODEME BASARILI!
                        
                        Yolcu: BUSE GOK
                        Ucus: """ + ucuslar[secim].getUcusNo()
                        + "\nKoltuk: " + koltuk
                        + "\nTutar: " + fiyat + " TL"
                        + "\nOdeme: " + yontem
                );

            } else {

                JOptionPane.showMessageDialog(
                        this,
                        "Odeme zaten yapildi."
                );

            }

        });

        add(anaPanel);

    }

    public static void main(String[] args) {

        new UcakBiletSistemi().setVisible(true);

    }
}