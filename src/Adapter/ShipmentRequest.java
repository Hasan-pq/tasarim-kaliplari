package Adapter;

import java.util.SimpleTimeZone;

public class ShipmentRequest {

    private String nereden;
    private String nereye;
    private double kg;

    public ShipmentRequest(String nereden, String nereye, double kg) {
        this.nereden = nereden;
        this.nereye = nereye;
        this.kg = kg;
    }

    public String getNereden() {
        return nereden;
    }

    public void setNereden(String nereden) {
        this.nereden = nereden;
    }

    public String getNereye() {
        return nereye;
    }

    public void setNereye(String nereye) {
        this.nereye = nereye;
    }

    public double getKg() {
        return kg;
    }

    public void setKg(double kg) {
        this.kg = kg;
    }
}
