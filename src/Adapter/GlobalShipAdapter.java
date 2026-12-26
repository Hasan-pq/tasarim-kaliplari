package Adapter;

public class GlobalShipAdapter implements KargoHizmetiTarget{

    private static final String[] DURUMLAR = {"Hazırlanıyor", "Aktarma merkezinde", "Yolda", "Teslim edildi"};
    private static final double LB_PER_KG = 2.20462;

    private GlobalShipApiAdeptee adaptee;
    public GlobalShipAdapter(GlobalShipApiAdeptee adatee){
        this.adaptee = adatee;
    }


    @Override
    public String gonderiOlustur(String nereden, String nereye, double kg) {
        double lb = kg * LB_PER_KG;                                     // birim: kg → lb
        long id = adaptee.createShipment(new ShipmentRequest(nereden, nereye, lb));
        return "GS-" + id;
    }

    @Override
    public String gonderiSorgula(String takipNo) {
        long id = Long.parseLong(takipNo.substring(3));                 // "GS-48213" → 48213
        return DURUMLAR[adaptee.trackStatus(id)];
    }
}
