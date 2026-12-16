import model.Bolum;
import model.Hasta;
import model.Randevu;
import model.RandevuDurumu;
import yapi.Kuyruk;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class Poliklinik {
    private final Set<Hasta> kayitliHastalar = new HashSet<>();
    private final List<Randevu> randevular = new ArrayList<>();
    private final Map<Bolum, Kuyruk<Randevu>> bekleyenler = new HashMap<>();

    public boolean hastaKaydet(Hasta hasta) {
        if (hasta == null) {
            throw new IllegalArgumentException;
        }
        if (kayitliHastalar.contains(hasta)) {
            return false;
        }
        kayitliHastalar.add(hasta);
        return true;
    }

    public Randevu randevuOlustur(Hasta hasta, Bolum bolum, String saat) {
        if (hasta == null || !kayitliHastalar.contains(hasta)) {
            throw new IllegalArgumentException;
        }
        Randevu yeniRandevu = new Randevu(hasta, bolum, saat);
        randevular.add(yeniRandevu);

        if (!bekleyenler.containsKey(bolum)) {
            bekleyenler.put(bolum, new Kuyruk<>());
        }
        bekleyenler.get(bolum).ekle(yeniRandevu);
        return yeniRandevu;
    }

    public Randevu siradakiniCagir(Bolum bolum) {
        Kuyruk<Randevu> kuyruk = bekleyenler.get(bolum);
        if (kuyruk == null || kuyruk.bosMu()) {
            System.out.println;
            return null;
        }
        Randevu siradaki = kuyruk.siradakiniAl();
        siradaki.durumGuncelle(RandevuDurumu.MUAYENEDE);
        System.out.println(bolum + " bölümünde sıradaki hasta çağrıldı: " + siradaki.getHasta().getAdSoyad());
        return siradaki;
    }

    public Map<Bolum, Integer> bolumBazindaBekleyenSayisi() {
        Map<Bolum, Integer> sayilar = new HashMap<>();
        for (Bolum bolum : Bolum.values()) {
            Kuyruk<Randevu> kuyruk = bekleyenler.get(bolum);
            sayilar.put(bolum, kuyruk == null ? 0 : kuyruk.boyut());
        }
        return sayilar;
    }

    public Bolum enKalabalikBolum() {
        Bolum enKalabalik = null;
        int enYuksekSayi = 0;
        Map<Bolum, Integer> sayilar = bolumBazindaBekleyenSayisi();

        for (Bolum bolum : Bolum.values()) {
            int sayi = sayilar.get(bolum);
            if (sayi > enYuksekSayi) {
                enYuksekSayi = sayi;
                enKalabalik = bolum;
            }
        }
        return enKalabalik;
    }

    public int tahminiBeklemeDakikasi(Bolum bolum) {
        Kuyruk<Randevu> kuyruk = bekleyenler.get(bolum);
        if (kuyruk == null) {
            return 0;
        }
        return kuyruk.boyut() * bolum.getMuayeneDakikasi();
    }

    public void randevulariSiraliYazdir(Comparator<Randevu> karsilastirici) {
        List<Randevu> kopya = new ArrayList<>(randevular);
        kopya.sort(karsilastirici);
        for (Randevu randevu : kopya) {
            System.out.println(randevu);
        }
    }

    public List<Randevu> getRandevular() {
        return randevular;
    }
}
