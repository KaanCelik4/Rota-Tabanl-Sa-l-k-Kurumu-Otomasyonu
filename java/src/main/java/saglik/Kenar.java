package saglik;

public class Kenar {
    private int hedefId;
    private double agirlik; // km cinsinden mesafe

    public Kenar(int hedefId, double agirlik) {
        this.hedefId = hedefId;
        this.agirlik = agirlik;
    }

    public int getHedefId()    { return hedefId; }
    public double getAgirlik() { return agirlik; }
}
