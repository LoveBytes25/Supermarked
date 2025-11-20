package supermarked.kasse;

import supermarked.data.Vare;

public class Kassebonlinje {
    private String navn;
    private int antal;
    private double prisPrStk;
    private double totalPris;
    private boolean erTilbud;
    private double normalPris;
    private double totalRabat;

    public Kassebonlinje(Vare vare, int antal) {
        this.navn = vare.getNavn();
        this.antal = antal;
        this.prisPrStk = vare.beregnPris();
        this.totalPris = antal * vare.beregnPris();
        this.erTilbud = vare.paaTilbud();
        this.normalPris = vare.getStandardPris();
        this.totalRabat = antal * vare.getRabat();
    }

    public String getNavn() {
        return navn;
    }

    public int getAntal() {
        return antal;
    }

    public double getPrisPrStk() {
        return prisPrStk;
    }

    public double getNormalPris() {
        return normalPris;
    }

    public double getTotalRabat() {
        return totalRabat;
    }

    public boolean erPaaTilbud() {
        return erTilbud;
    }

    public double getTotalPris() {
        return totalPris;
    }
}
