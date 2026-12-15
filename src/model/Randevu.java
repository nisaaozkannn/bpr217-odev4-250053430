package model;

public class Randevu {
    private final Hasta hasta;
    private final Bolum bolum;
    private final String saat;
    private RandevuDurumu durum;

    public Randevu(Hasta hasta, Bolum bolum, String saat) {
        if (hasta == null || bolum == null) {
            throw new IllegalArgumentException;
        }
        if (!saatGecerliMi(saat)) {
            throw new IllegalArgumentException;
        }
        this.hasta = hasta;
        this.bolum = bolum;
        this.saat = saat;
        this.durum = RandevuDurumu.BEKLIYOR;
    }

    private boolean saatGecerliMi(String saatDegeri) {
        if (saatDegeri == null || saatDegeri.length() != 5 || saatDegeri.charAt(2) != ':') {
            return false;
        }
        char s1 = saatDegeri.charAt(0);
        char s2 = saatDegeri.charAt(1);
        char d1 = saatDegeri.charAt(3);
        char d2 = saatDegeri.charAt(4);

        if (!Character.isDigit(s1) || !Character.isDigit(s2) ||
                !Character.isDigit(d1) || !Character.isDigit(d2)) {
            return false;
        }

        int saatSayi = Integer.parseInt(saatDegeri.substring(0, 2));
        int dakikaSayi = Integer.parseInt(saatDegeri.substring(3, 5));

        return saatSayi >= 0 && saatSayi <= 23 && dakikaSayi >= 0 && dakikaSayi <= 59;
    }

    public void durumGuncelle(RandevuDurumu yeniDurum) {
        if (yeniDurum == null) {
            throw new IllegalArgumentException;
        }
        if (this.durum.kapandiMi()) {
            throw new IllegalStateException;
        }
        this.durum = yeniDurum;
    }

    public Hasta getHasta() {
        return hasta;
    }

    public Bolum getBolum() {
        return bolum;
    }

    public String getSaat() {
        return saat;
    }

    public RandevuDurumu getDurum() {
        return durum;
    }

    @Override
    public String toString() {
        return "Randevu{" +
                "saat='" + saat + '\'' +
                ", bolum=" + bolum +
                ", hasta=" + hasta.getAdSoyad() + " (" + hasta.getHastaNo() + ")" +
                ", durum=" + durum +
                '}';
    }
}
