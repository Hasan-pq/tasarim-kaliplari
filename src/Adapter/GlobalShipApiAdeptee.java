package Adapter;

import java.util.Locale;

public class GlobalShipApiAdeptee {

    private long sonId = 4321;

    long createShipment(ShipmentRequest request){
        long id = ++sonId;
        System.out.printf(Locale.US, "[GlobalShip] #%d created: %s -> %s, %.2f lb%n",
                id, request.getNereden(), request.getNereye(), request.getKg());
        return id;

    }
    int trackStatus(long shipmentId){
        return 2;
    }
}
